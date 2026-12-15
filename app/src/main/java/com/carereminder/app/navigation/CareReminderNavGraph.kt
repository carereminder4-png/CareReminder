package com.carereminder.app.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.carereminder.app.presentation.addtask.AddTaskScreen
import com.carereminder.app.presentation.auth.AuthScreen
import com.carereminder.app.presentation.home.HomeScreen
import com.carereminder.app.presentation.settings.SettingsScreen
import com.carereminder.app.presentation.splash.SplashScreen
import com.carereminder.app.presentation.splash.SplashViewModel

@Composable
fun CareReminderNavGraph() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = SplashRoute
    ) {

        composable<SplashRoute> {

            val splashViewModel: SplashViewModel = viewModel()

            SplashScreen(
                viewModel = splashViewModel,

                onNavigateToHome = {

                    navController.navigate(HomeRoute) {

                        popUpTo<SplashRoute> {
                            inclusive = true
                        }
                    }
                },

                onNavigateToAuth = {

                    navController.navigate(AuthRoute) {

                        popUpTo<SplashRoute> {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable<AuthRoute> {

            AuthScreen(

                onAuthSuccess = {

                    navController.navigate(HomeRoute) {

                        popUpTo<AuthRoute> {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable<HomeRoute> {

            HomeScreen(

                onAddTaskClick = {
                    navController.navigate(
                        AddTaskRoute()
                    )
                },

                onEditTask = { taskId ->
                    navController.navigate(
                        AddTaskRoute(taskId)
                    )
                },

                onSettingsClick = {
                    navController.navigate(
                        SettingsRoute
                    )
                }
            )
        }

        composable<AddTaskRoute> { backStackEntry ->

            val route = backStackEntry.toRoute<AddTaskRoute>()

            AddTaskScreen(
                taskId = route.taskId,
                onTaskSaved = {
                    navController.popBackStack()
                },
                onTaskDeleted = {
                    navController.popBackStack()
                }
            )
        }

        composable<AddTaskRoute> { backStackEntry ->

            val route = backStackEntry.toRoute<AddTaskRoute>()

            AddTaskScreen(
                taskId = route.taskId,
                onTaskSaved = {
                    navController.popBackStack()
                },
                onTaskDeleted = {
                    navController.popBackStack()
                }
            )
        }

        composable<SettingsRoute> {

            SettingsScreen(

                onLogoutSuccess = {

                    navController.navigate(
                        AuthRoute
                    ) {

                        popUpTo<HomeRoute> {
                            inclusive = true
                        }
                    }
                }
            )
        }
    }
}