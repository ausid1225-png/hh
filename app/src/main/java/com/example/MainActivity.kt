package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.TouchApp
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.TouchApp
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.content.AthkarCategoryId
import com.example.ui.AthkariViewModel
import com.example.ui.components.FloatingGlassNavBar
import com.example.ui.components.GlassNavDestination
import com.example.ui.components.LiquidGlassBackground
import com.example.ui.screens.AthkarListScreen
import com.example.ui.screens.DailyProgressScreen
import com.example.ui.screens.FavoritesScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.SearchScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.TasbeehScreen
import com.example.ui.theme.AthkariTheme
import kotlinx.coroutines.launch

object AthkariRoutes {
    const val HOME = "home"
    const val ATHKAR_CATEGORY = "athkar/{categoryId}"
    const val TASBEEH = "tasbeeh"
    const val FAVORITES = "favorites"
    const val SEARCH = "search"
    const val PROGRESS = "progress"
    const val SETTINGS = "settings"

    fun categoryRoute(categoryId: AthkarCategoryId): String = "athkar/${categoryId.routeKey}"
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: AthkariViewModel = viewModel()
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()

            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                AthkariTheme(themeMode = uiState.settings.themeMode) {
                    AthkariAppRoot(viewModel = viewModel)
                }
            }
        }
    }
}

@Composable
fun AthkariAppRoot(viewModel: AthkariViewModel) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: AthkariRoutes.HOME
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    val showCopiedMessage: () -> Unit = {
        scope.launch {
            snackbarHostState.currentSnackbarData?.dismiss()
            snackbarHostState.showSnackbar("تم نسخ الذكر إلى الحافظة")
        }
    }

    val navDestinations = remember {
        listOf(
            GlassNavDestination(
                route = AthkariRoutes.HOME,
                label = "الرئيسية",
                selectedIcon = Icons.Filled.Home,
                unselectedIcon = Icons.Outlined.Home,
                testTag = "nav_home"
            ),
            GlassNavDestination(
                route = AthkariRoutes.TASBEEH,
                label = "المسبحة",
                selectedIcon = Icons.Filled.TouchApp,
                unselectedIcon = Icons.Outlined.TouchApp,
                testTag = "nav_tasbeeh"
            ),
            GlassNavDestination(
                route = AthkariRoutes.PROGRESS,
                label = "التقدم",
                selectedIcon = Icons.Filled.BarChart,
                unselectedIcon = Icons.Outlined.BarChart,
                testTag = "nav_progress"
            ),
            GlassNavDestination(
                route = AthkariRoutes.FAVORITES,
                label = "المفضلة",
                selectedIcon = Icons.Filled.Favorite,
                unselectedIcon = Icons.Outlined.FavoriteBorder,
                testTag = "nav_favorites"
            ),
            GlassNavDestination(
                route = AthkariRoutes.SETTINGS,
                label = "الإعدادات",
                selectedIcon = Icons.Filled.Settings,
                unselectedIcon = Icons.Outlined.Settings,
                testTag = "nav_settings"
            )
        )
    }

    val primaryRoutes = remember { navDestinations.map { it.route }.toSet() }
    val showBottomBar = currentRoute in primaryRoutes

    LiquidGlassBackground {
        Box(modifier = Modifier.fillMaxSize()) {
            NavHost(
                navController = navController,
                startDestination = AthkariRoutes.HOME,
                enterTransition = {
                    fadeIn(animationSpec = tween(260)) + slideInHorizontally(
                        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
                        initialOffsetX = { it / 12 }
                    )
                },
                exitTransition = {
                    fadeOut(animationSpec = tween(200)) + slideOutHorizontally(
                        animationSpec = tween(220),
                        targetOffsetX = { -it / 16 }
                    )
                },
                popEnterTransition = {
                    fadeIn(animationSpec = tween(260)) + slideInHorizontally(
                        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
                        initialOffsetX = { -it / 12 }
                    )
                },
                popExitTransition = {
                    fadeOut(animationSpec = tween(200)) + slideOutHorizontally(
                        animationSpec = tween(220),
                        targetOffsetX = { it / 16 }
                    )
                }
            ) {
                composable(AthkariRoutes.HOME) {
                    HomeScreen(
                        uiState = uiState,
                        onOpenCategory = { cat ->
                            navController.navigate(AthkariRoutes.categoryRoute(cat))
                        },
                        onOpenTasbeeh = {
                            navController.navigate(AthkariRoutes.TASBEEH) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        },
                        onOpenSearch = {
                            navController.navigate(AthkariRoutes.SEARCH)
                        },
                        onOpenProgress = {
                            navController.navigate(AthkariRoutes.PROGRESS) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }

                composable(
                    route = AthkariRoutes.ATHKAR_CATEGORY,
                    arguments = listOf(navArgument("categoryId") { type = NavType.StringType })
                ) { entry ->
                    val categoryKey = entry.arguments?.getString("categoryId")
                    val categoryId = AthkarCategoryId.fromRouteKey(categoryKey)
                    AthkarListScreen(
                        categoryId = categoryId,
                        uiState = uiState,
                        onSwitchCategory = { nextCat ->
                            navController.navigate(AthkariRoutes.categoryRoute(nextCat)) {
                                popUpTo(AthkariRoutes.ATHKAR_CATEGORY) { inclusive = true }
                                launchSingleTop = true
                            }
                        },
                        onBack = { navController.popBackStack() },
                        onIncrementThikr = { item -> viewModel.incrementThikr(item) },
                        onResetThikr = { item -> viewModel.resetThikr(item) },
                        onResetCategory = { cat -> viewModel.resetCategory(cat) },
                        onToggleFavorite = { id -> viewModel.toggleFavorite(id) },
                        onCopied = showCopiedMessage
                    )
                }

                composable(AthkariRoutes.TASBEEH) {
                    TasbeehScreen(
                        uiState = uiState,
                        onIncrement = { viewModel.incrementTasbeeh() },
                        onResetSession = { viewModel.resetTasbeehSession() },
                        onSelectPreset = { preset -> viewModel.selectTasbeehPreset(preset) },
                        onSelectTarget = { target -> viewModel.updateTasbeehTarget(target) }
                    )
                }

                composable(AthkariRoutes.FAVORITES) {
                    FavoritesScreen(
                        uiState = uiState,
                        onIncrementThikr = { item -> viewModel.incrementThikr(item) },
                        onResetThikr = { item -> viewModel.resetThikr(item) },
                        onToggleFavorite = { id -> viewModel.toggleFavorite(id) },
                        onCopied = showCopiedMessage,
                        onExploreSearch = { navController.navigate(AthkariRoutes.SEARCH) }
                    )
                }

                composable(AthkariRoutes.SEARCH) {
                    SearchScreen(
                        uiState = uiState,
                        onQueryChange = { viewModel.updateSearchQuery(it) },
                        onSelectFilter = { viewModel.selectSearchCategoryFilter(it) },
                        onBack = { navController.popBackStack() },
                        onIncrementThikr = { item -> viewModel.incrementThikr(item) },
                        onResetThikr = { item -> viewModel.resetThikr(item) },
                        onToggleFavorite = { id -> viewModel.toggleFavorite(id) },
                        onCopied = showCopiedMessage
                    )
                }

                composable(AthkariRoutes.PROGRESS) {
                    DailyProgressScreen(
                        uiState = uiState,
                        onOpenCategory = { cat ->
                            navController.navigate(AthkariRoutes.categoryRoute(cat))
                        }
                    )
                }

                composable(AthkariRoutes.SETTINGS) {
                    SettingsScreen(
                        uiState = uiState,
                        onSetThemeMode = { viewModel.setThemeMode(it) },
                        onSetFontScale = { viewModel.setFontScale(it) },
                        onSetHapticEnabled = { viewModel.setHapticEnabled(it) },
                        onSetShowVirtue = { viewModel.setShowVirtueCard(it) },
                        onClearAllProgress = { viewModel.clearAllProgress() }
                    )
                }
            }

            // Floating Translucent Bottom Navigation Bar
            AnimatedVisibility(
                visible = showBottomBar,
                enter = slideInVertically(initialOffsetY = { it }) + fadeIn(),
                exit = slideOutVertically(targetOffsetY = { it }) + fadeOut(),
                modifier = Modifier.align(Alignment.BottomCenter)
            ) {
                FloatingGlassNavBar(
                    destinations = navDestinations,
                    currentRoute = currentRoute,
                    onSelect = { dest ->
                        if (currentRoute != dest.route) {
                            navController.navigate(dest.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    }
                )
            }

            SnackbarHost(
                hostState = snackbarHostState,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = if (showBottomBar) 96.dp else 24.dp, start = 20.dp, end = 20.dp)
            ) { data ->
                Snackbar(
                    snackbarData = data,
                    shape = RoundedCornerShape(18.dp),
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = MaterialTheme.colorScheme.onPrimary
                )
            }
        }
    }
}
