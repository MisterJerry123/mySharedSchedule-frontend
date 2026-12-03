package com.misterjerry.mysharedschedule

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.misterjerry.mysharedschedule.presentation.navigation.AppNavigation

@Composable
@Preview
fun App() {
    Box(modifier = Modifier.safeContentPadding()) {
        AppNavigation()
    }
}