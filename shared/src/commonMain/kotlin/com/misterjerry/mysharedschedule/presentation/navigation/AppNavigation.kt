package com.misterjerry.mysharedschedule.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.misterjerry.mysharedschedule.core.network.HttpClientFactory
import com.misterjerry.mysharedschedule.data.repository.FakeStatusRepositoryImpl
import com.misterjerry.mysharedschedule.data.repository.RemoteLoginRepositoryImpl
import com.misterjerry.mysharedschedule.presentation.screen.login.LoginRoot
import com.misterjerry.mysharedschedule.presentation.screen.login.LoginViewModel
import com.misterjerry.mysharedschedule.presentation.screen.mySchedule.MyScheduleRoot
import com.misterjerry.mysharedschedule.presentation.screen.mySchedule.MyScheduleViewModel

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = Route.Login
    ) {
        composable<Route.Login> {
            LoginRoot(LoginViewModel(RemoteLoginRepositoryImpl(HttpClientFactory.create())), onLoginSucceeded = {
                navController.navigate(Route.MySchedule)
            })
        }
        composable<Route.MySchedule> {
            MyScheduleRoot(MyScheduleViewModel(FakeStatusRepositoryImpl()))
        }
    }
}