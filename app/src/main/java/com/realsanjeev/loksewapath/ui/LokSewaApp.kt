package com.realsanjeev.loksewapath.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Assignment
import androidx.compose.material.icons.outlined.CenterFocusStrong
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.PersonOutline
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.navArgument
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.realsanjeev.loksewapath.ui.screens.FoundationPlaceholderScreen
import com.realsanjeev.loksewapath.ui.screens.HomeRoute
import com.realsanjeev.loksewapath.ui.screens.LearnRoute
import com.realsanjeev.loksewapath.ui.screens.PaperDetailScreen
import com.realsanjeev.loksewapath.ui.screens.UnitDetailScreen
import com.realsanjeev.loksewapath.ui.theme.LokSewaTheme
import com.realsanjeev.loksewapath.ui.theme.LokSewaType
import kotlinx.coroutines.launch

private enum class TopDestination(
    val route: String,
    val label: String,
    val icon: ImageVector,
) {
    Home("home", "Home", Icons.Outlined.Home),
    Learn("learn", "Learn", Icons.Outlined.MenuBook),
    Practice("practice", "Practice", Icons.Outlined.CenterFocusStrong),
    Mocks("mocks", "Mocks", Icons.AutoMirrored.Outlined.Assignment),
    Profile("profile", "Profile", Icons.Outlined.PersonOutline),
}

@Composable
fun LokSewaApp() {
    val navController = rememberNavController()
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val isTopLevel = currentRoute == null || TopDestination.entries.any { it.route == currentRoute }
    val colors = LokSewaTheme.colors

    fun showMessage(message: String) {
        scope.launch {
            snackbarHostState.currentSnackbarData?.dismiss()
            snackbarHostState.showSnackbar(message)
        }
    }

    fun navigateTo(route: String) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = colors.paper,
        contentWindowInsets = WindowInsets.safeDrawing,
        snackbarHost = { SnackbarHost(snackbarHostState) },
        bottomBar = {
            if (isTopLevel) {
                Column {
                    HorizontalDivider(color = colors.line, thickness = 0.7.dp)
                    NavigationBar(
                        containerColor = colors.surface.copy(alpha = 0.97f),
                        tonalElevation = 0.dp,
                    ) {
                        TopDestination.entries.forEach { destination ->
                            NavigationBarItem(
                                selected = currentRoute == destination.route,
                                onClick = {
                                    if (currentRoute != destination.route) navigateTo(destination.route)
                                },
                                icon = {
                                    Icon(
                                        imageVector = destination.icon,
                                        contentDescription = destination.label,
                                        modifier = Modifier.padding(1.dp),
                                    )
                                },
                                label = {
                                    Text(
                                        text = destination.label,
                                        style = LokSewaType.tabLabel,
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = colors.brand,
                                    selectedTextColor = colors.brand,
                                    indicatorColor = colors.brandSoft,
                                    unselectedIconColor = colors.muted,
                                    unselectedTextColor = colors.muted,
                                ),
                            )
                        }
                    }
                }
            }
        },
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = TopDestination.Home.route,
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .consumeWindowInsets(innerPadding),
            enterTransition = { fadeIn(tween(180)) },
            exitTransition = { fadeOut(tween(120)) },
            popEnterTransition = { fadeIn(tween(180)) },
            popExitTransition = { fadeOut(tween(120)) },
        ) {
            composable(TopDestination.Home.route) {
                HomeRoute(
                    onNavigate = ::navigateTo,
                    onMessage = ::showMessage,
                    onOpenFocus = {
                        navController.navigate("learn/unit/paper-2/5")
                    },
                )
            }
            composable(TopDestination.Learn.route) {
                LearnRoute(
                    onOpenUnit = { paperId, unitId ->
                        navController.navigate("learn/unit/$paperId/$unitId")
                    },
                    onOpenPaper = { paperId ->
                        navController.navigate("learn/paper/$paperId")
                    },
                )
            }
            composable(
                route = "learn/unit/{paperId}/{unitId}",
                arguments = listOf(
                    navArgument("paperId") { type = NavType.StringType },
                    navArgument("unitId") { type = NavType.StringType },
                ),
            ) { entry ->
                UnitDetailScreen(
                    paperId = entry.arguments?.getString("paperId").orEmpty(),
                    unitId = entry.arguments?.getString("unitId").orEmpty(),
                    onBack = { navController.popBackStack() },
                )
            }
            composable(
                route = "learn/paper/{paperId}",
                arguments = listOf(
                    navArgument("paperId") { type = NavType.StringType },
                ),
            ) { entry ->
                PaperDetailScreen(
                    paperId = entry.arguments?.getString("paperId").orEmpty(),
                    onBack = { navController.popBackStack() },
                )
            }
            composable(TopDestination.Practice.route) {
                FoundationPlaceholderScreen(
                    eyebrow = "Practice",
                    title = "Practice, deliberately.",
                    description = "Paper I objective drills and Paper II written answers.",
                    nextLabel = "The daily mix, weak-topic diagnosis and written-practice entry are the next Compose slice.",
                )
            }
            composable(TopDestination.Mocks.route) {
                FoundationPlaceholderScreen(
                    eyebrow = "Mock tests",
                    title = "Mocks that feel like the room.",
                    description = "Paper I: 50 MCQ + 6 short + 2 long. Paper II: 4 short + 8 long.",
                    nextLabel = "The timed-paper engine, negative marking and written analysis are the next Compose slice.",
                )
            }
            composable(TopDestination.Profile.route) {
                FoundationPlaceholderScreen(
                    eyebrow = "Your desk",
                    title = "Progress, not pressure.",
                    description = "Two-paper progress, streak and free-study access.",
                    nextLabel = "Paper progress, the free-study card and settings are the next Compose slice.",
                )
            }
        }
    }
}
