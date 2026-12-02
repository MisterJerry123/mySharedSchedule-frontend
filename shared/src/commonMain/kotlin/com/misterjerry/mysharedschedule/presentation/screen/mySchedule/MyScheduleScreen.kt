package com.misterjerry.mysharedschedule.presentation.screen.mySchedule

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.misterjerry.mysharedschedule.domain.model.StatusType
import com.misterjerry.mysharedschedule.presentation.component.StatusChoiceButton

@Composable
fun MyScheduleScreen(
    userState: MyScheduleState,
    onStatusClick: (StatusType) -> (Unit),
    onChangeText: (String) -> Unit
) {
    Column {
        Text("MySharedSchedule")
        Text("서로의 하루를 조금 더 가까이")
        Box(modifier = Modifier.padding(horizontal = 10.dp)) {
            Column(modifier = Modifier.padding(10.dp)) {
                Text("나의 현재 상태")
                Spacer(modifier = Modifier.padding(bottom = 10.dp))
                LazyVerticalGrid(
                    columns = GridCells.Fixed(3),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)

                ) {
                    items(StatusType.entries) { it ->
                        if (userState.status.name == it.name) {
                            StatusChoiceButton(it.name, { onStatusClick(it) }, true)
                        } else {
                            StatusChoiceButton(it.name, { onStatusClick(it) }, false)
                        }
                    }

                }
                OutlinedTextField(
                    modifier = Modifier.fillMaxWidth()
                        .padding(top = 10.dp),
                    onValueChange = { onChangeText(it) },
                    value = userState.returnMessage,
                    placeholder = {
                        Text("사유를 입력하시오.")
                    }
                )

            }
        }
    }

}

@Preview(showBackground = true)
@Composable
fun MyScheduleScreenPreview() {
    Surface(modifier = Modifier.fillMaxSize()) {

        MyScheduleScreen(MyScheduleState(StatusType.OFFICE, "", ""), {}, {})

    }
}