package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.VideoLibrary
import androidx.compose.material.icons.outlined.AccountCircle
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.VideoLibrary
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.ui.MovieViewModel
import com.example.ui.screens.*
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Support modern Edge-to-Edge full bleeding layout
        enableEdgeToEdge()

        setContent {
            MyApplicationTheme {
                val viewModel: MovieViewModel by viewModels {
                    MovieViewModel.provideFactory(application)
                }

                val selectedMovie by viewModel.selectedMovie.collectAsStateWithLifecycle()
                val playingMovie by viewModel.playingMovie.collectAsStateWithLifecycle()

                // State-driven routing overlay structure
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color(0xFF0A0A0A))
                ) {
                    when {
                        // 1. Fullscreen Immersive Landscape Video Player (hides all surrounding UI)
                        playingMovie != null -> {
                            val movie = playingMovie!!
                            PlayerScreen(
                                movie = movie,
                                onBackClick = { viewModel.playMovie(null) }
                            )
                            BackHandler {
                                viewModel.playMovie(null)
                            }
                        }

                        // 2. Overlapping Detail Screen
                        selectedMovie != null -> {
                            val movie = selectedMovie!!
                            DetailScreen(
                                movie = movie,
                                viewModel = viewModel,
                                onBackClick = { viewModel.selectMovie(null) },
                                onPlayClick = { viewModel.playMovie(it) }
                            )
                            BackHandler {
                                viewModel.selectMovie(null)
                            }
                        }

                        // 3. Primary App Workspace
                        else -> {
                            MainWorkspace(viewModel)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun MainWorkspace(viewModel: MovieViewModel) {
    var currentTab by remember { mutableStateOf("home") }

    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = Color(0xFF121212),
                contentColor = Color.White,
                tonalElevation = 8.dp,
                modifier = Modifier
                    .testTag("app_navigation_bar")
                    .windowInsetsPadding(WindowInsets.navigationBars)
            ) {
                // Home Tab
                NavigationBarItem(
                    selected = currentTab == "home",
                    onClick = { currentTab = "home" },
                    icon = {
                        Icon(
                            imageVector = if (currentTab == "home") Icons.Filled.Home else Icons.Outlined.Home,
                            contentDescription = "Home tab"
                        )
                    },
                    label = { Text("Home") },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color.White,
                        unselectedIconColor = Color.Gray,
                        selectedTextColor = Color.White,
                        unselectedTextColor = Color.Gray,
                        indicatorColor = Color.Red.copy(alpha = 0.25f)
                    ),
                    modifier = Modifier.testTag("tab_home")
                )

                // Search Tab
                NavigationBarItem(
                    selected = currentTab == "search",
                    onClick = { currentTab = "search" },
                    icon = {
                        Icon(
                            imageVector = if (currentTab == "search") Icons.Filled.Search else Icons.Outlined.Search,
                            contentDescription = "Search tab"
                        )
                    },
                    label = { Text("Search") },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color.White,
                        unselectedIconColor = Color.Gray,
                        selectedTextColor = Color.White,
                        unselectedTextColor = Color.Gray,
                        indicatorColor = Color.Red.copy(alpha = 0.25f)
                    ),
                    modifier = Modifier.testTag("tab_search")
                )

                // Watchlist Tab
                NavigationBarItem(
                    selected = currentTab == "watchlist",
                    onClick = { currentTab = "watchlist" },
                    icon = {
                        Icon(
                            imageVector = if (currentTab == "watchlist") Icons.Filled.VideoLibrary else Icons.Outlined.VideoLibrary,
                            contentDescription = "Watchlist tab"
                        )
                    },
                    label = { Text("Watchlist") },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color.White,
                        unselectedIconColor = Color.Gray,
                        selectedTextColor = Color.White,
                        unselectedTextColor = Color.Gray,
                        indicatorColor = Color.Red.copy(alpha = 0.25f)
                    ),
                    modifier = Modifier.testTag("tab_watchlist")
                )

                // Profile Tab
                NavigationBarItem(
                    selected = currentTab == "profile",
                    onClick = { currentTab = "profile" },
                    icon = {
                        Icon(
                            imageVector = if (currentTab == "profile") Icons.Filled.AccountCircle else Icons.Outlined.AccountCircle,
                            contentDescription = "Profile tab"
                        )
                    },
                    label = { Text("Profile") },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = Color.White,
                        unselectedIconColor = Color.Gray,
                        selectedTextColor = Color.White,
                        unselectedTextColor = Color.Gray,
                        indicatorColor = Color.Red.copy(alpha = 0.25f)
                    ),
                    modifier = Modifier.testTag("tab_profile")
                )
            }
        },
        modifier = Modifier.fillMaxSize()
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (currentTab) {
                "home" -> HomeScreen(
                    viewModel = viewModel,
                    onMovieClick = { viewModel.selectMovie(it) },
                    onPlayClick = { viewModel.playMovie(it) }
                )
                "search" -> SearchScreen(
                    viewModel = viewModel,
                    onMovieClick = { viewModel.selectMovie(it) }
                )
                "watchlist" -> WatchlistScreen(
                    viewModel = viewModel,
                    onMovieClick = { viewModel.selectMovie(it) }
                )
                "profile" -> ProfileScreen(
                    viewModel = viewModel
                )
            }
        }
    }
}
