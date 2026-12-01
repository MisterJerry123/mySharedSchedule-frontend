package com.misterjerry.mysharedschedule.presentation.screen.mySchedule

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.misterjerry.mysharedschedule.domain.model.StatusType

@Composable
fun MyScheduleScreen(
    selectedStatus: StatusType,
    onStatusClick:(StatusType)->(Unit)
){
    LazyRow() {
        items(StatusType.entries){
            TextButton(onClick ={onStatusClick(it)}){
                if(it.name==selectedStatus.name){
                    Text(color = Color.Red, text = it.name)

                }
                else{
                    Text(color = Color.Black, text = it.name)

                }
            }
            Spacer(modifier = Modifier.width(10.dp))
        }

    }

}

@Preview(showBackground = true)
@Composable
fun MyScheduleScreenPreview(){
    MyScheduleScreen(StatusType.OFFICE,{})
}