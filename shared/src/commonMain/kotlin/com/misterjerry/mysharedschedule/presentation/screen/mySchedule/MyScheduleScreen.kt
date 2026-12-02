package com.misterjerry.mysharedschedule.presentation.screen.mySchedule

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.misterjerry.mysharedschedule.domain.model.StatusType
import com.misterjerry.mysharedschedule.presentation.component.StatusChoiceButton

@Composable
fun MyScheduleScreen(
    selectedStatus: StatusType,
    onStatusClick: (StatusType) -> (Unit)
) {
    Column {
        Text("MySharedSchedule")
        Text("서로의 하루를 조금 더 가까이")
        Column {
            Text("나의 현재 상태")
            LazyVerticalGrid(
                columns = GridCells.Fixed(3)
            ) {
                items(StatusType.entries) { it ->
                    if (selectedStatus.name == it.name) {
                        StatusChoiceButton(it.name, { onStatusClick(it) }, true)
                    } else {
                        StatusChoiceButton(it.name, { onStatusClick(it) }, false)
                    }
                }

            }
        }
    }

}

@Preview(showBackground = true)
@Composable
fun MyScheduleScreenPreview() {
    Surface(modifier = Modifier.fillMaxSize()) {

        MyScheduleScreen(StatusType.OFFICE, {})
    }
}