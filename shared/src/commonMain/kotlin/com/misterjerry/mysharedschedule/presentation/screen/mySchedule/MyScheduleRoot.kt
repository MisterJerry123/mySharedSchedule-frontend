package com.misterjerry.mysharedschedule.presentation.screen.mySchedule

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState

@Composable
fun MyScheduleRoot(
    viewModel: MyScheduleViewModel
) {
    val myScheduleState = viewModel.state.collectAsState()


    MyScheduleScreen(
        onStatusClick = {
            viewModel.selectStatus(it)
        },
        userState = myScheduleState.value,
        onChangeText = {
            viewModel.changeStatusMessage(it)
        },
    )
}