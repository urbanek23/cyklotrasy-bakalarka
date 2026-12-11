package com.example.bakalarka.ui.theme.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import com.example.bakalarka.R
import com.example.bakalarka.engine.EdgeColor
import com.example.bakalarka.levels.level1Graph
import com.example.bakalarka.ui.theme.components.GraphView
import com.example.bakalarka.ui.theme.components.PathView
import com.example.bakalarka.ui.theme.components.BrushView
import com.example.bakalarka.generator.Level1Phase1Generator

private val phase1RouteLengths = listOf(1, 3, 7)

private fun stationDrawable(id: Int): Int {
    return when (id) {
        1 -> R.drawable.level1house
        2 -> R.drawable.level1swing
        3 -> R.drawable.level1icecream
        4 -> R.drawable.level1appletree
        5 -> R.drawable.level1bench
        6 -> R.drawable.level1duck
        7 -> R.drawable.level1slide
        8 -> R.drawable.level1castle
        9 -> R.drawable.level1fountain
        10 -> R.drawable.level1circus
        else -> R.drawable.level1house
    }
}

@Composable
fun Level1Phase1Screen(
    onPhaseCompleted: () -> Unit
) {

    val sidePanelWidth = 135.dp

    var currentTaskIndex by remember {
        mutableIntStateOf(0)
    }

    var generatedLevel by remember {
        mutableStateOf(
            Level1Phase1Generator.generateLevel(
                graph = level1Graph,
                routeLength = phase1RouteLengths[0]
            )
        )
    }

    var selectedBrush by remember {
        mutableStateOf(EdgeColor.RED)
    }

    val stations = generatedLevel?.nodeIds?.map {
        stationDrawable(it)
    } ?: emptyList()

    val segmentColors = remember {
        mutableStateListOf<EdgeColor?>().apply {
            repeat(generatedLevel?.correctColors?.size ?: 0) {
                add(null)
            }
        }
    }

    var dialogMessage by remember {
        mutableStateOf<String?>(null)
    }

    var advanceAfterDialog by remember {
        mutableStateOf(false)
    }

    fun generateNextTask() {

        val nextTaskIndex = currentTaskIndex + 1

        if (nextTaskIndex < phase1RouteLengths.size) {

            val newLevel = Level1Phase1Generator.generateLevel(
                graph = level1Graph,
                routeLength = phase1RouteLengths[nextTaskIndex]
            )

            if (newLevel != null) {

                currentTaskIndex = nextTaskIndex
                generatedLevel = newLevel

                segmentColors.clear()

                repeat(newLevel.correctColors.size) {
                    segmentColors.add(null)
                }

                selectedBrush = EdgeColor.RED

            } else {
                dialogMessage = "Nepodarilo sa vygenerovať ďalšiu úlohu."
            }

        } else {
            onPhaseCompleted()
        }
    }

    fun continueAfterDialog() {

        dialogMessage = null

        if (advanceAfterDialog) {
            advanceAfterDialog = false
            generateNextTask()
        }
    }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {

        Image(
            painter = painterResource(id = R.drawable.level1background),
            contentDescription = null,
            contentScale = ContentScale.FillBounds,
            modifier = Modifier.fillMaxSize()
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp)
        ) {

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(42.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Vyfarbi cestičky",
                    fontSize = 20.sp,
                    color = Color(0xFF285C45)
                )
            }

            Row(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                ) {
                    GraphView(graph = level1Graph)
                }

                Column(
                    modifier = Modifier
                        .width(sidePanelWidth)
                        .fillMaxHeight(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    BrushView(
                        imageRes = R.drawable.level1redbrush,
                        selected = selectedBrush == EdgeColor.RED,
                        onClick = {
                            selectedBrush = EdgeColor.RED
                        }
                    )

                    BrushView(
                        imageRes = R.drawable.level1bluebrush,
                        selected = selectedBrush == EdgeColor.BLUE,
                        onClick = {
                            selectedBrush = EdgeColor.BLUE
                        }
                    )

                    BrushView(
                        imageRes = R.drawable.level1yellowbrush,
                        selected = selectedBrush == EdgeColor.YELLOW,
                        onClick = {
                            selectedBrush = EdgeColor.YELLOW
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(76.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .background(
                            Color(0xFFFFFBEF),
                            RoundedCornerShape(18.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    PathView(
                        stations = stations,
                        segmentColors = segmentColors,
                        onSegmentClick = { index ->
                            segmentColors[index] = selectedBrush
                        }
                    )
                }

                Box(
                    modifier = Modifier
                        .width(sidePanelWidth)
                        .fillMaxHeight(),
                    contentAlignment = Alignment.Center
                ) {
                    Button(
                        onClick = {

                            if (segmentColors.any { it == null }) {
                                dialogMessage = "Musíš vyfarbiť všetky úseky!"
                                advanceAfterDialog = false
                            } else {
                                if (segmentColors.toList() == generatedLevel?.correctColors) {
                                    dialogMessage = "Správne!"
                                    advanceAfterDialog = true

                                } else {
                                    dialogMessage = "Nesprávne. Skús to znova!"
                                    advanceAfterDialog = false
                                }
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        contentPadding = PaddingValues(
                            horizontal = 4.dp,
                            vertical = 8.dp
                        )
                    ) {
                        Text(
                            text = "Skontrolovať",
                            fontSize = 12.sp,
                            maxLines = 1
                        )
                    }
                }
            }
        }
    }

    if (dialogMessage != null) {

        AlertDialog(
            onDismissRequest = {
                continueAfterDialog()
            },
            text = {
                Text(dialogMessage!!)
            },
            confirmButton = {
                Button(
                    onClick = {
                        continueAfterDialog()
                    }
                ) {
                    Text("OK")
                }
            }
        )
    }
}
