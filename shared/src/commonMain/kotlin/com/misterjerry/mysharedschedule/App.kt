package com.misterjerry.mysharedschedule

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.misterjerry.mysharedschedule.data.repository.FakeStatusRepositoryImpl
import com.misterjerry.mysharedschedule.presentation.screen.mySchedule.MyScheduleRoot
import com.misterjerry.mysharedschedule.presentation.screen.mySchedule.MyScheduleViewModel
import org.jetbrains.compose.resources.painterResource

import mysharedschedule.shared.generated.resources.Res
import mysharedschedule.shared.generated.resources.compose_multiplatform

@Composable
@Preview
fun App() {
    Box(modifier = Modifier.safeContentPadding()){
        MyScheduleRoot(MyScheduleViewModel(FakeStatusRepositoryImpl()))
    }
}