package com.misterjerry.mysharedschedule.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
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
    NavHost(
        navController = navController,
        startDestination = Route.Login
    ) {
        composable<Route.Login> {
            LoginRoot(LoginViewModel(RemoteLoginRepositoryImpl(HttpClientFactory.create())), onLoginSucceeded = {
                navController.navigate(Route.MySchedule)
            },
                onSignUpButtonClicked = {
                    navController.navigate(Route.SignUp)
                })
        }
        composable<Route.MySchedule> {
            MyScheduleRoot(MyScheduleViewModel(RemoteStatusRepositoryImpl(HttpClientFactory.create())))
        }
        composable<Route.SignUp>{
            SignUpRoot(
                SignUpViewModel(RemoteSignUpRepositoryImpl(HttpClientFactory.create())),
                onSignUpSucceeded = {
                    navController.navigate(Route.Login)
                },
            )
        }
    }
}