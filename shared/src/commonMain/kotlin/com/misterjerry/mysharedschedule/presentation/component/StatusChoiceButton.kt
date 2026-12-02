package com.misterjerry.mysharedschedule.presentation.component

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.misterjerry.mysharedschedule.domain.model.StatusType

@Composable
fun StatusChoiceButton(name: String, onClick: () -> Unit,isChose: Boolean) {
    Box(contentAlignment = Alignment.Center, modifier = Modifier.clickable{onClick()}) {
        Text(
            modifier = Modifier
                .fillMaxWidth()
                .border(color = Color.Black, width = 1.dp, shape = RoundedCornerShape(16.dp))
                .padding(10.dp),
            textAlign = TextAlign.Center,
            color = if(isChose) Color.Red else Color.Black,
            text = name,

        )
    }

}

@Composable
@Preview(showBackground = true)
fun StatusChoiceButtonPreview() {

    StatusChoiceButton("테스트", {},true)
}