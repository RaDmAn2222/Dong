package com.radman2222.dong.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.radman2222.dong.domain.Currency
import com.radman2222.dong.ui.screens.AboutScreen
import com.radman2222.dong.ui.screens.AddExpenseScreen
import com.radman2222.dong.ui.screens.AddGroupScreen
import com.radman2222.dong.ui.screens.AddPersonScreen
import com.radman2222.dong.ui.screens.CurrencyScreen
import com.radman2222.dong.ui.screens.EditGroupScreen
import com.radman2222.dong.ui.screens.EditExpenseScreen
import com.radman2222.dong.ui.screens.EditPersonScreen
import com.radman2222.dong.ui.screens.ExpensesScreen
import com.radman2222.dong.ui.screens.GroupScreen
import com.radman2222.dong.ui.screens.HomeScreen
import com.radman2222.dong.ui.screens.InsightsScreen
import com.radman2222.dong.ui.screens.PersonScreen
import com.radman2222.dong.ui.screens.SettingsScreen
import com.radman2222.dong.ui.screens.SplashScreen
import com.radman2222.dong.ui.screens.ThemeScreen
import com.radman2222.dong.viewmodel.DongViewModel

@Composable
fun NavGraph(viewModel: DongViewModel) {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.Splash
    ) {

        composable(Routes.Splash) {
            SplashScreen(navController, viewModel)
        }

        composable(Routes.Home) {

            HomeScreen(navController, viewModel)

        }

        composable(Routes.AddGroup) {
            AddGroupScreen(navController, viewModel)
        }

        composable(
            route = Routes.Group,
            arguments = listOf(
                navArgument("groupID") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->

            val groupID = backStackEntry.arguments?.getInt("groupID") ?: return@composable

            GroupScreen(
                navController = navController,
                viewModel = viewModel,
                groupID = groupID
            )
        }

        composable(
            route = Routes.EditGroup,
            arguments = listOf(
                navArgument("groupID") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->

            val groupID = backStackEntry.arguments?.getInt("groupID") ?: return@composable

            EditGroupScreen(
                navController = navController,
                viewModel = viewModel,
                groupID = groupID
            )
        }

        composable(
            route = Routes.AddExpense,
            arguments = listOf(
                navArgument("groupID") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->

            val groupID = backStackEntry.arguments?.getInt("groupID")?: return@composable

            AddExpenseScreen(
                navController = navController,
                viewModel = viewModel,
                groupID = groupID
            )

        }

        composable(
            route = Routes.Expense,
            arguments = listOf(
                navArgument("groupID") {
                    type = NavType.IntType
                },
                navArgument("expenseID") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->

            val groupID = backStackEntry.arguments?.getInt("groupID")
                ?: return@composable

            val expenseID = backStackEntry.arguments?.getInt("expenseID")
                ?: return@composable

            ExpensesScreen(
                navController = navController,
                viewModel = viewModel,
                groupID = groupID,
                expenseID = expenseID
            )
        }

        composable(
            route = Routes.EditExpense,
            arguments = listOf(
                navArgument("groupID") {
                    type = NavType.IntType
                },
                navArgument("expenseID") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->

            val groupID = backStackEntry.arguments?.getInt("groupID")
                ?: return@composable

            val expenseID = backStackEntry.arguments?.getInt("expenseID")
                ?: return@composable

            EditExpenseScreen(
                navController = navController,
                viewModel = viewModel,
                groupID = groupID,
                expenseID = expenseID
            )
        }

        composable(
            route = Routes.AddPerson,
            arguments = listOf(
                navArgument("groupID") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->

            val groupID = backStackEntry.arguments?.getInt("groupID") ?: return@composable

            AddPersonScreen(
                navController = navController,
                viewModel = viewModel,
                groupID = groupID
            )
        }

        composable(
            route = Routes.Person,
            arguments = listOf(
                navArgument("groupID") {
                    type = NavType.IntType
                },
                navArgument("personID") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->

            val groupID = backStackEntry.arguments?.getInt("groupID") ?: return@composable

            val personID = backStackEntry.arguments?.getInt("personID") ?: return@composable

            PersonScreen(
                navController = navController,
                viewModel = viewModel,
                groupID = groupID,
                personID = personID
            )
        }

        composable(
            route = Routes.EditPerson,
            arguments = listOf(
                navArgument("groupID") {
                    type = NavType.IntType
                },
                navArgument("personID") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->

            val groupID = backStackEntry.arguments?.getInt("groupID") ?: return@composable

            val personID = backStackEntry.arguments?.getInt("personID") ?: return@composable

            EditPersonScreen(
                navController = navController,
                viewModel = viewModel,
                groupID = groupID,
                personID = personID
            )
        }

        composable(Routes.Insights) {

            InsightsScreen(navController, viewModel)

        }

        composable(Routes.Settings) {

            SettingsScreen(navController, viewModel)

        }

        composable(Routes.Currency) {
            CurrencyScreen(navController, viewModel)
        }

        composable(Routes.Theme) {
            ThemeScreen(navController, viewModel)
        }

        composable(Routes.About) {
            AboutScreen(navController, viewModel)
        }

    }

}