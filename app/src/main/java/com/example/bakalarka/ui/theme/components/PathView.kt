package com.example.bakalarka.ui.theme.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import com.example.bakalarka.engine.EdgeColor

@Composable
fun PathView(
    stations: List<Int?>,
    segmentColors: List<EdgeColor?>,
    onSegmentClick: (Int) -> Unit, onStationClick: (Int) -> Unit = {}
) {
    Row(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        stations.forEachIndexed { index, imageRes ->

            if (imageRes != null) {

                Image(
                    painter = painterResource(id = imageRes),
                    contentDescription = null,
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .size(48.dp)
                        .clickable {
                            onStationClick(index)
                        }
                )

            } else {

                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .background(
                            Color(0xFFF5EFD9),
                            RoundedCornerShape(8.dp)
                        )
                        .border(
                            width = 2.dp,
                            color = Color(0xFF8DA58A),
                            shape = RoundedCornerShape(8.dp)
                        )
                        .clickable {
                            onStationClick(index)
                        },
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "?",
                        fontSize = 25.sp,
                        color = Color(0xFF8DA58A)
                    )
                }
            }

            if (index < stations.lastIndex) {

                val lineColor = when (segmentColors[index]) {
                    EdgeColor.RED -> Color(0xFFE34B43)
                    EdgeColor.BLUE -> Color(0xFF3986D8)
                    EdgeColor.YELLOW -> Color(0xFFF2C744)
                    null -> Color(0xFFD4D9C5)
                }

                Canvas(
                    modifier = Modifier
                        .weight(1f)
                        .height(36.dp)
                        .clickable {
                            onSegmentClick(index)
                        }
                ) {
                    drawLine(
                        color = lineColor,
                        start = androidx.compose.ui.geometry.Offset(
                            0f,
                            size.height / 2
                        ),
                        end = androidx.compose.ui.geometry.Offset(
                            size.width,
                            size.height / 2
                        ),
                        strokeWidth = 7.dp.toPx(),
                        cap = StrokeCap.Round
                    )
                }
            }
        }
    }
}
