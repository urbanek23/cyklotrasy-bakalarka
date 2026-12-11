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
import com.example.bakalarka.levels.level1Graph
import com.example.bakalarka.generator.Level1Phase2Generator
import com.example.bakalarka.generator.Level1Phase2Generator.phase2Difficulties
import com.example.bakalarka.generator.GeneratedPhase2Level
import com.example.bakalarka.ui.theme.components.GraphView
import com.example.bakalarka.ui.theme.components.PathView
import com.example.bakalarka.ui.theme.components.StationView

@Composable
fun Level1Phase2Screen() {

    val sidePanelWidth = 135.dp

    val generatedLevels = remember {
        Level1Phase2Generator.generatePhase2Levels(
            graph = level1Graph,
            difficultyGroups = phase2Difficulties
        )
    }

    var currentTaskIndex by remember {
        mutableIntStateOf(0)
    }

    val currentLevel: GeneratedPhase2Level? = generatedLevels.getOrNull(currentTaskIndex)

    val nodesById = level1Graph.nodes.associateBy {
        it.id
    }

    val missingIndices = currentLevel?.missingIndices ?: emptySet()

    val stationIds = remember(currentLevel) {
        mutableStateListOf<Int?>().apply {
            currentLevel?.nodeIds?.forEachIndexed { index, nodeId ->
                if (index in missingIndices) {
                    add(null)
                } else {
                    add(nodeId)
                }
            }
        }
    }

    var selectedStation by remember(currentTaskIndex) {
        mutableStateOf<Int?>(null)
    }

    var dialogMessage by remember {
        mutableStateOf<String?>(null)
    }

    var resetAfterDialog by remember {
        mutableStateOf(false)
    }

    var advanceAfterDialog by remember {
        mutableStateOf(false)
    }

    fun resetMissingStations() {

        missingIndices.forEach { index ->

            if (index in stationIds.indices) {
                stationIds[index] = null
            }
        }

        selectedStation = null
    }

    fun closeDialog() {

        dialogMessage = null

        if (resetAfterDialog) {
            resetMissingStations()
            resetAfterDialog = false
        }

        if (advanceAfterDialog) {
            currentTaskIndex++
            advanceAfterDialog = false
        }
    }

    fun checkAnswer() {

        if (stationIds.any { it == null }) {

            dialogMessage = "Musíš doplniť všetky stanovištia!"
            resetAfterDialog = false

        } else {

            if (
                currentLevel != null &&
                Level1Phase2Generator.isValidPhase2Answer(
                    graph = level1Graph,
                    stationIds = stationIds.toList(),
                    level = currentLevel
                )
            ) {

                dialogMessage = "Správne! Výborne!"
                resetAfterDialog = false
                advanceAfterDialog = true

            } else {

                dialogMessage = "Nie je to správne. Skús to znova!"
                resetAfterDialog = true
            }
        }
    }

    if (currentTaskIndex >= generatedLevels.size) {

        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Výborne!",
                fontSize = 24.sp,
                color = Color(0xFF285C45)
            )
        }

        return
    }

    if (currentLevel == null) {

        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Nepodarilo sa vygenerovať úlohu.",
                fontSize = 18.sp,
                color = Color.Red
            )
        }

        return
    }

    val stationImages = stationIds.map { nodeId ->

        if (nodeId == null) {
            null
        } else {
            nodesById[nodeId]?.imageRes
        }
    }

    val segmentColors = currentLevel.correctColors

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
                    text = "Doplň stanovištia. Po jednej cestičke sa nemsie chodiť viackrát!",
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
                    GraphView(
                        graph = level1Graph
                    )
                }

                Column(
                    modifier = Modifier
                        .width(sidePanelWidth)
                        .fillMaxHeight(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    level1Graph.nodes.chunked(2).forEach { rowNodes ->

                        Row(
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically
                        ) {

                            rowNodes.forEach { node ->

                                StationView(
                                    imageRes = node.imageRes,
                                    selected = selectedStation == node.id,
                                    onClick = {
                                        selectedStation = node.id
                                    }
                                )
                            }
                        }
                    }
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
                        stations = stationImages,
                        segmentColors = segmentColors,
                        onSegmentClick = {},
                        onStationClick = { index ->

                            if (index in missingIndices) {

                                if (stationIds[index] != null) {
                                    stationIds[index] = null
                                } else if (selectedStation != null) {
                                    stationIds[index] = selectedStation
                                    selectedStation = null
                                }
                            }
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
                            checkAnswer()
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
                closeDialog()
            },
            text = {
                Text(dialogMessage!!)
            },
            confirmButton = {

                Button(
                    onClick = {
                        closeDialog()
                    }
                ) {
                    Text("OK")
                }
            }
        )
    }
}
