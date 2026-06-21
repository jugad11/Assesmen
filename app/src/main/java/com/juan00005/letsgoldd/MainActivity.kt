package com.juan00005.letsgoldd

import DashboardScreen
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.juan00005.letsgoldd.data.pref.UserPreferences
import com.juan00005.letsgoldd.navigation.Destination
import com.juan00005.letsgoldd.ui.auth.AuthScreen
import com.juan00005.letsgoldd.ui.auth.AuthState
import com.juan00005.letsgoldd.ui.auth.AuthViewModel
import com.juan00005.letsgoldd.ui.favorites.FavoritesScreen
import com.juan00005.letsgoldd.ui.inventory.InventoryScreen
import com.juan00005.letsgoldd.ui.profile.ProfileScreen
import com.juan00005.letsgoldd.ui.theme.LetsgolddTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LetsgolddTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    LetGoldApp()
                }
            }
        }
    }
}

@Composable
fun LetGoldApp() {
    val context = LocalContext.current
    val userPreferences = remember {
        UserPreferences(context)
    }

    val userSession by userPreferences.userSession.collectAsState(initial = null)

    if (userSession == null) {
        return
    }

    val authViewModel: AuthViewModel = viewModel()
    val authState by authViewModel.uiState.collectAsState()

    val initialKey: NavKey =
        if (userSession?.isLoggedIn == true) {
            Destination.Dashboard(userSession?.name ?: "")
        } else {
            Destination.Auth
        }

    key(userSession?.isLoggedIn) {
        val backStack = rememberNavBackStack(initialKey)

        LaunchedEffect(authState) {
            // Hanya pindah ke Dashboard jika status Authenticated (setelah login berhasil)
            if (authState is AuthState.Authenticated) {
                val userName = (authState as AuthState.Authenticated).userName
                backStack.clear()
                backStack.add(Destination.Dashboard(userName))
            }
        }

        val entries = entryProvider<NavKey> {
            entry<Destination.Auth> {
                AuthScreen(
                    viewModel = authViewModel,
                    onAuthenticated = { userName ->
                        backStack.clear()
                        backStack.add(
                            Destination.Dashboard(userName)
                        )
                    }
                )
            }

            entry<Destination.Dashboard> { key ->
                DashboardScreen(
                    userName = key.userName,
                    onNavigateToFavorites = {
                        backStack.add(Destination.Favorites)
                    },
                    onNavigateToProfile = {
                        backStack.add(Destination.Profile)
                    },
                    onNavigateToInventory = {
                        backStack.add(Destination.Inventory)
                    },
                    onSignOut = {
                        authViewModel.signOut(context)
                    }
                )
            }

            entry<Destination.Favorites> {
                FavoritesScreen(
                    onItemClick = {
                        if (backStack.size > 1) {
                            backStack.removeAt(backStack.size - 1)
                        }
                    }
                )
            }

            entry<Destination.Profile> {
                ProfileScreen()
            }

            entry<Destination.Inventory> {
                InventoryScreen()
            }
        }

        NavDisplay(
            backStack = backStack,
            entryProvider = entries,
            onBack = {
                if (backStack.size > 1) {
                    backStack.removeAt(backStack.size - 1)
                }
            }
        )
    }
}
