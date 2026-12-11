const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const FARMER_UID = "farmer_arul_1";
const OTHER_UID = "buyer_muthu_2";
const ADMIN_UID = "admin_root_1";

const [emulatorHost, emulatorPortStr] = (process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085").split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

test("Unauthenticated users cannot read or write any collection", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  await assertFails(unauthDb.collection("users").doc(FARMER_UID).get());
  await assertFails(unauthDb.collection("listings").where("status", "==", "ACTIVE").get());
  await assertFails(
    unauthDb.collection("users").doc(FARMER_UID).collection("transactions").doc("tx_1").set({
      userId: FARMER_UID,
      kind: "INCOME",
      category: "Produce",
      crop: "Tomato",
      amountPaise: 256000,
      dateLocal: "2026-12-11",
      createdAt: new Date(Date.now() - 1000),
      updatedAt: new Date(Date.now() - 1000),
    })
  );
});

test("User profile: owner create/update succeeds; role escalation & cross-user read fail", async () => {
  const farmerDb = testEnv.authenticatedContext(FARMER_UID).firestore();
  const otherDb = testEnv.authenticatedContext(OTHER_UID).firestore();
  const now = new Date(Date.now() - 2000);

  await assertSucceeds(
    farmerDb.collection("users").doc(FARMER_UID).set({
      userId: FARMER_UID,
      displayName: "Arulselvan",
      role: "FARMER",
      locale: "ta",
      district: "Krishnagiri",
      village: "Bargur",
      contactConsent: false,
      onboardingComplete: true,
      createdAt: now,
      updatedAt: now,
    })
  );

  // Safe partial update succeeds
  await assertSucceeds(
    farmerDb.collection("users").doc(FARMER_UID).update({
      displayName: "Arulselvan K",
      locale: "en",
      updatedAt: new Date(Date.now() - 1000),
    })
  );

  // Role escalation or admin self-assignment must fail
  await assertFails(
    farmerDb.collection("users").doc(FARMER_UID).update({
      role: "ADMIN",
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Ghost field shadow update must fail
  await assertFails(
    farmerDb.collection("users").doc(FARMER_UID).update({
      verifiedBadge: true,
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Cross-user private profile read must fail
  await assertFails(otherDb.collection("users").doc(FARMER_UID).get());
});

test("Private finance ledger: owner CRUD succeeds; cross-user read & negative paise fail", async () => {
  const farmerDb = testEnv.authenticatedContext(FARMER_UID).firestore();
  const otherDb = testEnv.authenticatedContext(OTHER_UID).firestore();
  const now = new Date(Date.now() - 2000);

  await assertSucceeds(
    farmerDb.collection("users").doc(FARMER_UID).collection("transactions").doc("tx_1").set({
      userId: FARMER_UID,
      kind: "EXPENSE",
      category: "Seed",
      crop: "Paddy",
      amountPaise: 120000,
      dateLocal: "2026-12-11",
      note: "CO 51 paddy seed",
      createdAt: now,
      updatedAt: now,
    })
  );

  await assertSucceeds(
    farmerDb.collection("users").doc(FARMER_UID).collection("transactions").get()
  );

  // Cross-user finance access denied
  await assertFails(
    otherDb.collection("users").doc(FARMER_UID).collection("transactions").get()
  );

  // Zero or negative paise rejected
  await assertFails(
    farmerDb.collection("users").doc(FARMER_UID).collection("transactions").doc("tx_bad").set({
      userId: FARMER_UID,
      kind: "EXPENSE",
      category: "Seed",
      crop: "Paddy",
      amountPaise: 0,
      dateLocal: "2026-12-11",
      createdAt: now,
      updatedAt: now,
    })
  );
});

test("Marketplace listings: active filtered query succeeds; unfiltered query & buyer hijack fail", async () => {
  const farmerDb = testEnv.authenticatedContext(FARMER_UID).firestore();
  const buyerDb = testEnv.authenticatedContext(OTHER_UID).firestore();
  const adminDb = testEnv.authenticatedContext(ADMIN_UID, {
    email: "akashparamesh21@gmail.com",
    email_verified: true,
  }).firestore();
  const spoofAdminDb = testEnv.authenticatedContext("spoof_1", {
    email: "akashparamesh21@gmail.com",
    email_verified: false,
  }).firestore();
  const now = new Date(Date.now() - 2000);

  await assertSucceeds(
    farmerDb.collection("listings").doc("list_1").set({
      userId: FARMER_UID,
      sellerName: "Arulselvan",
      type: "PRODUCE",
      title: "Fresh Farm Tomatoes",
      quantity: 80,
      unit: "kg",
      pricePaise: 3200,
      district: "Krishnagiri",
      status: "ACTIVE",
      createdAt: now,
      updatedAt: now,
    })
  );

  // Filtered ACTIVE query succeeds for authenticated buyers
  await assertSucceeds(buyerDb.collection("listings").where("status", "==", "ACTIVE").get());

  // Unfiltered query denied for non-admin
  await assertFails(buyerDb.collection("listings").get());

  // Buyer cannot modify seller's listing
  await assertFails(
    buyerDb.collection("listings").doc("list_1").update({
      pricePaise: 100,
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Spoofed unverified admin email cannot hide listing
  await assertFails(
    spoofAdminDb.collection("listings").doc("list_1").update({
      status: "HIDDEN",
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // Verified admin can moderate listing status
  await assertSucceeds(
    adminDb.collection("listings").doc("list_1").update({
      status: "HIDDEN",
      updatedAt: new Date(Date.now() - 500),
    })
  );
});
