package com.example.feature.community

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Block
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.core.designsystem.CinematicScaffold
import com.example.core.designsystem.DockTab
import com.example.core.designsystem.EditorialHero
import com.example.core.designsystem.GlassFieldCard
import com.example.core.designsystem.LimeButton
import com.example.core.designsystem.SecondaryForestButton
import com.example.core.designsystem.SmartBanner
import com.example.core.designsystem.StatusPill
import com.example.core.designsystem.ThulirChoiceChip
import com.example.core.designsystem.ThulirColors
import com.example.core.designsystem.ThulirField
import com.example.core.designsystem.VignetteCardRow
import com.example.core.i18n.ThulirText
import com.example.navigation.ScreenIds
import com.example.presentation.ThulirAppState
import com.example.presentation.ThulirViewModel

@Composable
fun CommunityScreenHost(
    screenId: Int,
    argId: String,
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onSelectTab: (DockTab) -> Unit,
    onBack: () -> Unit
) {
    when (screenId) {
        ScreenIds.COMMUNITY_FEED -> CommunityFeed044(state, viewModel, onNavigate, onSelectTab, onBack)
        ScreenIds.CROP_GROUPS -> CropGroups045(state, viewModel, onNavigate, onSelectTab, onBack)
        ScreenIds.GROUP_DETAILS -> GroupDetails046(argId, state, viewModel, onNavigate, onBack)
        ScreenIds.CREATE_POST -> CreatePost047(argId, state, viewModel, onNavigate, onBack)
        ScreenIds.QUESTION_DETAILS -> QuestionDetails048(argId, state, viewModel, onNavigate, onBack)
        ScreenIds.MENTOR_DISCOVERY -> MentorDiscovery049(state, onNavigate, onSelectTab, onBack)
        ScreenIds.MENTOR_PROFILE -> MentorProfile050(argId, state, viewModel, onNavigate, onBack)
        ScreenIds.MESSAGES -> MessagesInbox051(state, onNavigate, onSelectTab, onBack)
        ScreenIds.PRIVATE_CHAT -> PrivateChat052(argId, state, viewModel, onBack)
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun CommunityFeed044(
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onSelectTab: (DockTab) -> Unit,
    onBack: () -> Unit
) {
    val locale = state.profile.locale
    val visiblePosts = remember(state.posts, state.blockedUserUids) {
        state.posts.filter { !it.hidden && !state.blockedUserUids.contains(it.authorUid) }
    }

    CinematicScaffold(
        screenTag = "screen_044",
        showBack = false,
        activeTab = DockTab.COMMUNITY,
        showDemoBanner = true,
        unreadCount = state.notifications.count { !it.read },
        onBack = onBack,
        onSearch = { onNavigate(ScreenIds.GLOBAL_SEARCH, "") },
        onNotifications = { onNavigate(ScreenIds.NOTIFICATIONS, "") },
        onSelectTab = onSelectTab
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            EditorialHero(
                eyebrow = ThulirText.pick(locale, "FARMER COMMUNITY", "விவசாயி சமூகம்"),
                title = ThulirText.pick(locale, "Ask, share & learn together", "கேளுங்கள், பகிருங்கள், கற்றுக்கொள்ளுங்கள்"),
                subtitle = ThulirText.pick(
                    locale,
                    "Crop discussions with verified mentors. Peer advice is community-sourced — verify treatments locally.",
                    "பயிர் குழுக்கள் மற்றும் வழிகாட்டிகளுடன் கலந்துரையாடல்."
                )
            )

            Column(
                modifier = Modifier.padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    ThulirChoiceChip("Crop Groups", false, { onNavigate(ScreenIds.CROP_GROUPS, "") })
                    ThulirChoiceChip("Mentors", false, { onNavigate(ScreenIds.MENTOR_DISCOVERY, "") })
                    ThulirChoiceChip("Messages", false, { onNavigate(ScreenIds.MESSAGES, "") })
                }

                LimeButton(
                    text = ThulirText.pick(locale, "Ask a Crop Question", "பயிர் கேள்வி கேட்கவும்"),
                    onClick = { onNavigate(ScreenIds.CREATE_POST, "") },
                    tag = "community_create_post_btn"
                )

                visiblePosts.forEach { post ->
                    GlassFieldCard(onClick = { onNavigate(ScreenIds.QUESTION_DETAILS, post.id) }) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            StatusPill(text = post.groupName)
                            Text(post.timeAgo, style = MaterialTheme.typography.labelMedium, color = ThulirColors.InkMuted)
                        }
                        Spacer(Modifier.height(6.dp))
                        Text(post.title, style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                        Spacer(Modifier.height(4.dp))
                        Text(post.body, style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted, maxLines = 2)
                        Spacer(Modifier.height(8.dp))
                        Text(
                            "${post.authorName} (${post.authorRole}) · ${post.answers.size} answers",
                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                            color = ThulirColors.InkPrimary
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CropGroups045(
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onSelectTab: (DockTab) -> Unit,
    onBack: () -> Unit
) {
    val locale = state.profile.locale
    CinematicScaffold(
        screenTag = "screen_045",
        showBack = true,
        activeTab = DockTab.COMMUNITY,
        onBack = onBack,
        onSearch = { onNavigate(ScreenIds.GLOBAL_SEARCH, "") },
        onNotifications = { onNavigate(ScreenIds.NOTIFICATIONS, "") },
        onSelectTab = onSelectTab
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            EditorialHero(
                eyebrow = "CROP GROUPS",
                title = ThulirText.pick(locale, "Join your crop circles", "பயிர் குழுக்களில் சேருங்கள்"),
                subtitle = ThulirText.pick(locale, "Idempotent join/leave — your feed stays focused on your crops.", "உங்கள் பயிர்களுக்கான குழுக்களைத் தேர்ந்தெடுக்கவும்.")
            )

            state.groups.forEach { grp ->
                GlassFieldCard(onClick = { onNavigate(ScreenIds.GROUP_DETAILS, grp.id) }) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(grp.cropName, style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                            Text("${grp.district} · ${grp.memberLabel}", style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
                        }
                        ThulirChoiceChip(
                            label = if (grp.joined) "Joined" else "Join",
                            selected = grp.joined,
                            onClick = { viewModel.toggleJoinGroup(grp.id) }
                        )
                    }
                    Spacer(Modifier.height(6.dp))
                    Text("Pinned: ${grp.pinnedGuide}", style = MaterialTheme.typography.labelMedium, color = ThulirColors.InkPrimary)
                }
            }
        }
    }
}

@Composable
private fun GroupDetails046(
    groupId: String,
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onBack: () -> Unit
) {
    val group = state.groups.firstOrNull { it.id == groupId } ?: state.groups.first()
    val posts = state.posts.filter { it.groupId == group.id && !it.hidden && !state.blockedUserUids.contains(it.authorUid) }

    CinematicScaffold(
        screenTag = "screen_046",
        showBack = true,
        onBack = onBack,
        onSearch = { onNavigate(ScreenIds.GLOBAL_SEARCH, "") },
        onNotifications = { onNavigate(ScreenIds.NOTIFICATIONS, "") }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            EditorialHero(
                eyebrow = "${group.district} · ${group.memberLabel}",
                title = group.cropName,
                subtitle = "Pinned note: ${group.pinnedGuide}"
            )

            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                LimeButton(
                    text = if (group.joined) "Joined · Leave" else "Join Group",
                    onClick = { viewModel.toggleJoinGroup(group.id) },
                    modifier = Modifier.weight(1f),
                    tag = "group_join_toggle_btn"
                )
                SecondaryForestButton(
                    text = "Post Question",
                    onClick = { onNavigate(ScreenIds.CREATE_POST, group.id) },
                    modifier = Modifier.weight(1f),
                    tag = "group_post_btn"
                )
            }

            if (posts.isEmpty()) {
                GlassFieldCard {
                    Text("No posts in this group yet.", style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                    Text("Start the first discussion for ${group.cropName}.", style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
                }
            } else {
                posts.forEach { post ->
                    VignetteCardRow(
                        title = post.title,
                        subtitle = "${post.authorName} · ${post.answers.size} answers · ${post.timeAgo}",
                        icon = Icons.Filled.Groups,
                        onClick = { onNavigate(ScreenIds.QUESTION_DETAILS, post.id) }
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun CreatePost047(
    preselectedGroupId: String,
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onBack: () -> Unit
) {
    val locale = state.profile.locale
    var selectedGroupId by remember { mutableStateOf(preselectedGroupId.ifBlank { state.groups.first().id }) }
    var title by remember { mutableStateOf("") }
    var body by remember { mutableStateOf("") }
    var errorMsg by remember { mutableStateOf<String?>(null) }

    CinematicScaffold(
        screenTag = "screen_047",
        showBack = true,
        showActions = false,
        onBack = onBack,
        bottomCta = {
            LimeButton(
                text = ThulirText.pick(locale, "Publish Question", "கேள்வியை பதிவிடவும்"),
                onClick = {
                    val createdId = viewModel.createCommunityPost(selectedGroupId, title, body)
                    if (createdId != null) {
                        onNavigate(ScreenIds.QUESTION_DETAILS, createdId)
                    } else {
                        errorMsg = "Please enter both a question title and details."
                    }
                },
                tag = "publish_community_post_btn"
            )
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            EditorialHero(
                eyebrow = "ASK COMMUNITY",
                title = ThulirText.pick(locale, "Post a farming question", "விவசாய கேள்வியைப் பதிவிடவும்"),
                subtitle = ThulirText.pick(locale, "Do not share personal phone numbers, Aadhaar, or bank details in public posts.", "தனிப்பட்ட விவரங்களை பொதுவில் பகிர வேண்டாம்.")
            )

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                state.groups.forEach { grp ->
                    ThulirChoiceChip(
                        label = grp.cropName,
                        selected = selectedGroupId == grp.id,
                        onClick = { selectedGroupId = grp.id }
                    )
                }
            }

            ThulirField(
                label = "Question title",
                value = title,
                onValueChange = { title = it; errorMsg = null },
                placeholder = "e.g., Leaf curling in 35-day tomato crop",
                error = errorMsg,
                tag = "post_title_input"
            )

            ThulirField(
                label = "Crop stage, symptoms & district",
                value = body,
                onValueChange = { body = it; errorMsg = null },
                placeholder = "Describe soil moisture, crop age, and recent rainfall...",
                singleLine = false,
                tag = "post_body_input"
            )
        }
    }
}

@Composable
private fun QuestionDetails048(
    postId: String,
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onBack: () -> Unit
) {
    val post = state.posts.firstOrNull { it.id == postId } ?: state.posts.first()
    var replyText by remember { mutableStateOf("") }
    var showReportDialog by remember { mutableStateOf(false) }

    if (showReportDialog) {
        AlertDialog(
            onDismissRequest = { showReportDialog = false },
            title = { Text("Report Content") },
            text = { Text("Flag this post for moderation review (spam, unsafe chemical claim, or harassment)?") },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.submitModerationReport("COMMUNITY_POST", post.id, "Reported by community member")
                    showReportDialog = false
                }) { Text("Submit Report") }
            },
            dismissButton = {
                TextButton(onClick = { showReportDialog = false }) { Text("Cancel") }
            }
        )
    }

    CinematicScaffold(
        screenTag = "screen_048",
        showBack = true,
        onBack = onBack,
        onSearch = { onNavigate(ScreenIds.GLOBAL_SEARCH, "") },
        onNotifications = { onNavigate(ScreenIds.NOTIFICATIONS, "") }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            EditorialHero(
                eyebrow = "${post.groupName} · ${post.timeAgo}",
                title = post.title,
                subtitle = "By ${post.authorName} (${post.authorRole})"
            )

            GlassFieldCard {
                Text(post.body, style = MaterialTheme.typography.bodyLarge, color = ThulirColors.InkPrimary)
                Spacer(Modifier.height(10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    StatusPill(text = "Community discussion · Verify treatments locally", isWarning = true)
                    IconButton(onClick = { showReportDialog = true }) {
                        Icon(Icons.Filled.Flag, contentDescription = "Report post", tint = ThulirColors.InkMuted)
                    }
                }
            }

            Text(
                "Answers (${post.answers.size})",
                style = MaterialTheme.typography.titleMedium,
                color = ThulirColors.IvoryText
            )

            post.answers.forEach { ans ->
                GlassFieldCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(ans.authorName, style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                            Text(ans.authorRole, style = MaterialTheme.typography.labelMedium, color = ThulirColors.InkMuted)
                        }
                        ThulirChoiceChip(
                            label = "Helpful (${ans.helpfulCount})",
                            selected = ans.votedByMe,
                            onClick = { viewModel.toggleHelpfulVote(post.id, ans.id) }
                        )
                    }
                    Spacer(Modifier.height(8.dp))
                    Text(ans.text, style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkPrimary)
                }
            }

            ThulirField(
                label = "Add your answer",
                value = replyText,
                onValueChange = { replyText = it },
                placeholder = "Share practical field steps or official extension guidance...",
                singleLine = false,
                tag = "answer_input_field"
            )
            LimeButton(
                text = "Post Answer",
                onClick = {
                    if (replyText.isNotBlank()) {
                        viewModel.addAnswerToPost(post.id, replyText)
                        replyText = ""
                    }
                },
                tag = "submit_answer_btn"
            )
            Spacer(Modifier.height(20.dp))
        }
    }
}

@Composable
private fun MentorDiscovery049(
    state: ThulirAppState,
    onNavigate: (Int, String) -> Unit,
    onSelectTab: (DockTab) -> Unit,
    onBack: () -> Unit
) {
    val locale = state.profile.locale
    CinematicScaffold(
        screenTag = "screen_049",
        showBack = true,
        activeTab = DockTab.COMMUNITY,
        showDemoBanner = true,
        onBack = onBack,
        onSearch = { onNavigate(ScreenIds.GLOBAL_SEARCH, "") },
        onNotifications = { onNavigate(ScreenIds.NOTIFICATIONS, "") },
        onSelectTab = onSelectTab
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            EditorialHero(
                eyebrow = "MENTOR DIRECTORY",
                title = ThulirText.pick(locale, "Connect with experienced mentors", "அனுபவ வழிகாட்டிகள்"),
                subtitle = ThulirText.pick(
                    locale,
                    "Years of experience are self-reported unless marked Verified Mentor.",
                    "அனுபவ ஆண்டுகள் சுய-அறிவிப்பு; சரிபார்க்கப்பட்ட வழிகாட்டிகள் தனியாக காட்டப்படும்."
                )
            )

            state.mentors.filter { !state.blockedUserUids.contains(it.uid) }.forEach { mentor ->
                VignetteCardRow(
                    title = mentor.name,
                    subtitle = "${mentor.primaryCrop} · ${mentor.district} · ${mentor.yearsReported} yrs (reported) · ${mentor.languages}",
                    badge = if (mentor.verified) "Verified Mentor" else "Community Mentor",
                    icon = Icons.Filled.School,
                    tag = "mentor_card_${mentor.uid}",
                    onClick = { onNavigate(ScreenIds.MENTOR_PROFILE, mentor.uid) }
                )
            }
        }
    }
}

@Composable
private fun MentorProfile050(
    mentorUid: String,
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onNavigate: (Int, String) -> Unit,
    onBack: () -> Unit
) {
    val mentor = state.mentors.firstOrNull { it.uid == mentorUid } ?: state.mentors.first()

    CinematicScaffold(
        screenTag = "screen_050",
        showBack = true,
        onBack = onBack,
        onSearch = { onNavigate(ScreenIds.GLOBAL_SEARCH, "") },
        onNotifications = { onNavigate(ScreenIds.NOTIFICATIONS, "") },
        bottomCta = {
            LimeButton(
                text = "Message ${mentor.name} in App",
                onClick = {
                    val chatId = viewModel.openOrCreateChat(mentor.uid, mentor.name, "Mentor")
                    onNavigate(ScreenIds.PRIVATE_CHAT, chatId)
                },
                tag = "message_mentor_btn"
            )
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            EditorialHero(
                eyebrow = if (mentor.verified) "VERIFIED MENTOR" else "COMMUNITY MENTOR",
                title = mentor.name,
                subtitle = "${mentor.district} · Languages: ${mentor.languages}"
            )

            GlassFieldCard {
                StatusPill(
                    text = if (mentor.verified) "Verified Mentor Badge" else "Not officially verified",
                    isGold = mentor.verified,
                    isWarning = !mentor.verified
                )
                Spacer(Modifier.height(8.dp))
                Text("Crops: ${mentor.crops.joinToString(", ")}", style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                Spacer(Modifier.height(4.dp))
                Text(
                    "Reported experience: ${mentor.yearsReported} years. In-app messaging keeps your phone number private.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = ThulirColors.InkMuted
                )
            }
        }
    }
}

@Composable
private fun MessagesInbox051(
    state: ThulirAppState,
    onNavigate: (Int, String) -> Unit,
    onSelectTab: (DockTab) -> Unit,
    onBack: () -> Unit
) {
    val locale = state.profile.locale
    val threads = state.chatThreads.filter { !state.blockedUserUids.contains(it.peerUid) }

    CinematicScaffold(
        screenTag = "screen_051",
        showBack = true,
        activeTab = DockTab.COMMUNITY,
        onBack = onBack,
        onSearch = { onNavigate(ScreenIds.GLOBAL_SEARCH, "") },
        onNotifications = { onNavigate(ScreenIds.NOTIFICATIONS, "") },
        onSelectTab = onSelectTab
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            EditorialHero(
                eyebrow = "IN-APP MESSAGES",
                title = ThulirText.pick(locale, "Your conversations", "உங்கள் செய்திகள்"),
                subtitle = ThulirText.pick(locale, "Chat safely without exposing personal phone numbers.", "தனிப்பட்ட தொலைபேசி எண்ணை பகிராமல் பாதுகாப்பாக உரையாடுங்கள்.")
            )

            if (threads.isEmpty()) {
                GlassFieldCard {
                    Text("No active chats.", style = MaterialTheme.typography.titleMedium, color = ThulirColors.InkPrimary)
                    Text("Message a seller, buyer, or mentor to start a private thread.", style = MaterialTheme.typography.bodyMedium, color = ThulirColors.InkMuted)
                }
            } else {
                threads.forEach { thread ->
                    VignetteCardRow(
                        title = thread.peerName,
                        subtitle = "${thread.peerRole} · ${thread.lastMessage} (${thread.lastTime})",
                        badge = if (thread.unreadCount > 0) "${thread.unreadCount} unread" else null,
                        icon = Icons.AutoMirrored.Filled.Chat,
                        tag = "chat_thread_${thread.id}",
                        onClick = { onNavigate(ScreenIds.PRIVATE_CHAT, thread.id) }
                    )
                }
            }
        }
    }
}

@Composable
private fun PrivateChat052(
    chatId: String,
    state: ThulirAppState,
    viewModel: ThulirViewModel,
    onBack: () -> Unit
) {
    val thread = state.chatThreads.firstOrNull { it.id == chatId } ?: state.chatThreads.first()
    val isBlocked = state.blockedUserUids.contains(thread.peerUid)
    var messageInput by remember { mutableStateOf("") }
    var showBlockDialog by remember { mutableStateOf(false) }

    if (showBlockDialog) {
        AlertDialog(
            onDismissRequest = { showBlockDialog = false },
            title = { Text("Block ${thread.peerName}?") },
            text = { Text("Blocking hides their messages and community posts. You can unblock anytime in Privacy & Security.") },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.blockUser(thread.peerUid, thread.peerName)
                    showBlockDialog = false
                }) { Text("Block User") }
            },
            dismissButton = {
                TextButton(onClick = { showBlockDialog = false }) { Text("Cancel") }
            }
        )
    }

    CinematicScaffold(
        screenTag = "screen_052",
        showBack = true,
        showActions = false,
        onBack = onBack,
        bottomCta = {
            if (!isBlocked) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        ThulirField(
                            label = "Message",
                            value = messageInput,
                            onValueChange = { messageInput = it },
                            placeholder = "Type message...",
                            tag = "chat_message_input"
                        )
                    }
                    LimeButton(
                        text = "Send",
                        onClick = {
                            if (messageInput.isNotBlank()) {
                                viewModel.sendChatMessage(thread.id, messageInput)
                                messageInput = ""
                            }
                        },
                        modifier = Modifier.padding(top = 18.dp).fillMaxWidth(0.28f),
                        tag = "send_chat_btn"
                    )
                }
            }
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(thread.peerName, style = MaterialTheme.typography.titleLarge, color = ThulirColors.IvoryText)
                    Text("${thread.peerRole} · Participant-only chat", style = MaterialTheme.typography.labelMedium, color = ThulirColors.SageSecondary)
                }
                Row {
                    IconButton(onClick = {
                        viewModel.submitModerationReport("CHAT", thread.id, "Reported inappropriate message")
                    }) {
                        Icon(Icons.Filled.Flag, contentDescription = "Report user", tint = ThulirColors.SageSecondary)
                    }
                    IconButton(onClick = { showBlockDialog = true }) {
                        Icon(Icons.Filled.Block, contentDescription = "Block user", tint = ThulirColors.SageSecondary)
                    }
                }
            }

            if (isBlocked) {
                SmartBanner {
                    Text("You blocked ${thread.peerName}. Messaging is disabled.", color = ThulirColors.IvoryText)
                }
            }

            thread.messages.forEach { msg ->
                GlassFieldCard(selected = msg.senderIsMe) {
                    Text(
                        text = if (msg.senderIsMe) "You · ${msg.timestamp}" else "${thread.peerName} · ${msg.timestamp}",
                        style = MaterialTheme.typography.labelMedium,
                        color = ThulirColors.InkMuted
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(msg.text, style = MaterialTheme.typography.bodyLarge, color = ThulirColors.InkPrimary)
                }
            }
            Spacer(Modifier.height(20.dp))
        }
    }
}
