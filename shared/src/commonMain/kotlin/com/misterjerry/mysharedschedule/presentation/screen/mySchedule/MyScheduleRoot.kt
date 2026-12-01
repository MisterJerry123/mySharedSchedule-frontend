package com.misterjerry.mysharedschedule.presentation.screen.mySchedule

import androidx.compose.runtime.Composable

@Composable
fun MyScheduleRoot(
    viewModel: MyScheduleViewModel
) {

    val state = viewModel.state.value

    MyScheduleScreen(
        onStatusClick = {
            viewModel.selectStatus(it)
        }
    )
}