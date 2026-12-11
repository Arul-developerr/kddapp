package com.example

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.credentials.CredentialManager
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.core.designsystem.DockTab
import com.example.core.designsystem.ThulirTheme
import com.example.core.i18n.AppLocale
import com.example.data.remote.GoogleAuthHelper
import com.example.data.remote.configureAppCheck
import com.example.feature.ai.ThulirAiScreenHost
import com.example.feature.community.CommunityScreenHost
import com.example.feature.farm.FarmAdvisoryScreenHost
import com.example.feature.home.HomeDiscoveryScreenHost
import com.example.feature.mandifinance.MandiFinanceServicesScreenHost
import com.example.feature.marketplace.MarketplaceScreenHost
import com.example.feature.onboarding.OnboardingScreenHost
import com.example.feature.prices.PriceCompareScreenHost
import com.example.feature.profile.ProfileBusinessAdminScreenHost
import com.example.feature.schemes.SchemesScreenHost
import com.example.navigation.ScreenIds
import com.example.navigation.ScreenRoute
import com.example.presentation.ThulirViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // CRITICAL: Configure Firebase App Check before Compose UI, ViewModels, or Firebase calls
        configureAppCheck(this, intent)

        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT)
        )

        setContent {
            val viewModel: ThulirViewModel = viewModel(factory = ThulirViewModel.factory(applicationContext))
            ThulirAppRoot(viewModel = viewModel)
        }
    }
}

@Composable
private fun ThulirAppRoot(viewModel: ThulirViewModel) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val navController = rememberNavController()
    val snackbarHostState = remember { SnackbarHostState() }
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember { CredentialManager.create(context) }

    // Silent auto sign-in for returning Google-authenticated users
    LaunchedEffect(Unit) {
        GoogleAuthHelper.attemptAutoSignIn(
            context = context,
            credentialManager = credentialManager,
            onAuthSuccess = { viewModel.onGoogleSignInSuccess() },
            onUnauthenticated = {},
            scope = scope
        )
    }

    LaunchedEffect(state.statusMessage) {
        val msg = state.statusMessage
        if (!msg.isNullOrBlank()) {
            snackbarHostState.showSnackbar(msg)
            viewModel.clearStatusMessage()
        }
    }

    val navigateTo: (Int, String) -> Unit = { targetId, arg ->
        navController.navigate(ScreenRoute(targetId, arg)) {
            launchSingleTop = true
        }
    }

    val selectTab: (DockTab) -> Unit = { tab ->
        navController.navigate(ScreenRoute(tab.routeId, "")) {
            launchSingleTop = true
        }
    }

    val goBack: () -> Unit = {
        if (!navController.popBackStack()) {
            navController.navigate(ScreenRoute(ScreenIds.HOME_DASHBOARD, "")) {
                launchSingleTop = true
            }
        }
    }

    ThulirTheme(isTamil = state.profile.locale == AppLocale.TAMIL) {
        Box(modifier = Modifier.fillMaxSize()) {
            NavHost(
                navController = navController,
                startDestination = ScreenRoute(ScreenIds.SPLASH, "")
            ) {
                composable<ScreenRoute> { backStackEntry ->
                    val route = backStackEntry.toRoute<ScreenRoute>()
                    val screenId = route.screenId
                    val argId = route.argId

                    when (screenId) {
                        in 1..9 -> OnboardingScreenHost(
                            screenId = screenId,
                            state = state,
                            viewModel = viewModel,
                            onNavigate = navigateTo,
                            onBack = goBack
                        )
                        in 10..14 -> HomeDiscoveryScreenHost(
                            screenId = screenId,
                            state = state,
                            viewModel = viewModel,
                            onNavigate = navigateTo,
                            onSelectTab = selectTab,
                            onBack = goBack
                        )
                        in 15..22 -> SchemesScreenHost(
                            screenId = screenId,
                            argId = argId,
                            state = state,
                            viewModel = viewModel,
                            onNavigate = navigateTo,
                            onSelectTab = selectTab,
                            onBack = goBack
                        )
                        in 23..37 -> MarketplaceScreenHost(
                            screenId = screenId,
                            argId = argId,
                            state = state,
                            viewModel = viewModel,
                            onNavigate = navigateTo,
                            onSelectTab = selectTab,
                            onBack = goBack
                        )
                        in 38..43 -> PriceCompareScreenHost(
                            screenId = screenId,
                            argId = argId,
                            state = state,
                            viewModel = viewModel,
                            onNavigate = navigateTo,
                            onSelectTab = selectTab,
                            onBack = goBack
                        )
                        in 44..52 -> CommunityScreenHost(
                            screenId = screenId,
                            argId = argId,
                            state = state,
                            viewModel = viewModel,
                            onNavigate = navigateTo,
                            onSelectTab = selectTab,
                            onBack = goBack
                        )
                        in 53..65 -> FarmAdvisoryScreenHost(
                            screenId = screenId,
                            argId = argId,
                            state = state,
                            viewModel = viewModel,
                            onNavigate = navigateTo,
                            onSelectTab = selectTab,
                            onBack = goBack
                        )
                        in 66..80 -> MandiFinanceServicesScreenHost(
                            screenId = screenId,
                            argId = argId,
                            state = state,
                            viewModel = viewModel,
                            onNavigate = navigateTo,
                            onSelectTab = selectTab,
                            onBack = goBack
                        )
                        in 81..84 -> ThulirAiScreenHost(
                            screenId = screenId,
                            argId = argId,
                            state = state,
                            viewModel = viewModel,
                            onNavigate = navigateTo,
                            onSelectTab = selectTab,
                            onBack = goBack
                        )
                        in 85..103 -> ProfileBusinessAdminScreenHost(
                            screenId = screenId,
                            argId = argId,
                            state = state,
                            viewModel = viewModel,
                            onNavigate = navigateTo,
                            onSelectTab = selectTab,
                            onBack = goBack
                        )
                        else -> HomeDiscoveryScreenHost(
                            screenId = ScreenIds.HOME_DASHBOARD,
                            state = state,
                            viewModel = viewModel,
                            onNavigate = navigateTo,
                            onSelectTab = selectTab,
                            onBack = goBack
                        )
                    }
                }
            }

            SnackbarHost(
                hostState = snackbarHostState,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .navigationBarsPadding()
                    .padding(bottom = 86.dp, start = 16.dp, end = 16.dp)
            )
        }
    }
}
