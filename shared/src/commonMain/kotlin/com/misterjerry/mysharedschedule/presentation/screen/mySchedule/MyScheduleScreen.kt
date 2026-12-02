package com.misterjerry.mysharedschedule.presentation.screen.mySchedule

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.misterjerry.mysharedschedule.domain.model.StatusType
import com.misterjerry.mysharedschedule.presentation.component.StatusChoiceButton

@Composable
fun MyScheduleScreen(
    userState: MyScheduleState,
    onStatusClick: (StatusType) -> (Unit),
    onChangeText: (String) -> Unit
) {
    Column(modifier = Modifier.background(color = Color(248, 249, 251))) {
        Text(
            modifier = Modifier.padding(start = 10.dp),
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            text = "MySharedSchedule"
        )
        Spacer(modifier = Modifier.padding(vertical = 5.dp))
        Text(
            modifier = Modifier.padding(start = 10.dp),
            text = "서로의 하루를 조금 더 가까이"
        )
        Spacer(modifier = Modifier.padding(vertical = 5.dp))
        Text(
            modifier = Modifier.padding(start = 10.dp),
            text = "오늘도 함께, 좋은 하루",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            modifier = Modifier.padding(start = 10.dp),
            text = "동료들이 어떤 하루를 보내는지 살펴보세요!"
        )
        Spacer(modifier = Modifier.padding(vertical = 15.dp))

        Box(
            modifier = Modifier.padding(horizontal = 10.dp)
                .border(width = 1.dp, color = Color.Gray, shape = RoundedCornerShape(10.dp))
        ) {
            Column(
                modifier = Modifier.padding(20.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("나의 현재 상태")
                    Text("지금 상태를 알려주세요!", color = Color(127,138,154))
                }
                Spacer(modifier = Modifier.padding(bottom = 10.dp))
                LazyVerticalGrid(
                    columns = GridCells.Fixed(3),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)

                ) {
                    items(StatusType.entries) {
                        if (userState.status.name == it.name) {
                            StatusChoiceButton(it.label, { onStatusClick(it) }, true)
                        } else {
                            StatusChoiceButton(it.label, { onStatusClick(it) }, false)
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