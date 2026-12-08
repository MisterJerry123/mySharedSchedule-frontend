package com.misterjerry.mysharedschedule.presentation.navigation

import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.misterjerry.mysharedschedule.core.network.HttpClientFactory
import com.misterjerry.mysharedschedule.data.repository.remote.RemoteLoginRepositoryImpl
import com.misterjerry.mysharedschedule.data.repository.remote.RemoteSignUpRepositoryImpl
import com.misterjerry.mysharedschedule.data.repository.remote.RemoteStatusRepositoryImpl
import com.misterjerry.mysharedschedule.presentation.screen.login.LoginRoot
import com.misterjerry.mysharedschedule.presentation.screen.login.LoginViewModel
import com.misterjerry.mysharedschedule.presentation.screen.mySchedule.MyScheduleRoot
import com.misterjerry.mysharedschedule.presentation.screen.mySchedule.MyScheduleViewModel
import com.misterjerry.mysharedschedule.presentation.screen.signup.SignUpRoot
import com.misterjerry.mysharedschedule.presentation.screen.signup.SignUpViewModel

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val items = listOf("내 현황", "내 일정", "동료 현환")
    var selectedIndex by rememberSaveable { mutableIntStateOf(0) }

    val destination = backStackEntry?.destination


    val showBottomNavigation: Boolean =
        destination != null &&
                (!destination.hasRoute<Route.Login>()) &&
                (!destination.hasRoute<Route.SignUp>())



    Scaffold(
        bottomBar = {
            if (showBottomNavigation) {
                NavigationBar {
                    items.forEachIndexed { index, item ->
                        NavigationBarItem(
                            icon = { Text(item) },
                            selected = selectedIndex == index,
                            onClick = { selectedIndex = index }
                        )
                    }
                }
            }
        }
    ) {
        NavHost(
            navController = navController,
            startDestination = Route.Login
        ) {
            composable<Route.Login> {
                LoginRoot(
                    LoginViewModel(RemoteLoginRepositoryImpl(HttpClientFactory.create())),
                    onLoginSucceeded = {
                        navController.navigate(Route.MySchedule)
                    },
                    onSignUpButtonClicked = {
                        navController.navigate(Route.SignUp)
                    })
            }
            composable<Route.MySchedule> {
                MyScheduleRoot(MyScheduleViewModel(RemoteStatusRepositoryImpl(HttpClientFactory.create())))
            }
            composable<Route.SignUp> {
                SignUpRoot(
                    SignUpViewModel(RemoteSignUpRepositoryImpl(HttpClientFactory.create())),
                    onSignUpSucceeded = {
                        navController.navigate(Route.Login)
                    },
                )
            }
        }
    }
}
