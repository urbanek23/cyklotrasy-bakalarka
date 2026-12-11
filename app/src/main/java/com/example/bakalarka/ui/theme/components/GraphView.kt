package com.example.bakalarka.ui.theme.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.bakalarka.engine.Graph
import com.example.bakalarka.engine.EdgeColor

@Composable
fun GraphView(graph: Graph) {

    BoxWithConstraints(
        modifier = Modifier.fillMaxSize()
    ) {

        val nodeSize = 58.dp

        Canvas(
            modifier = Modifier.fillMaxSize()
        ) {

            graph.edges.forEach { edge ->

                val fromNode = graph.nodes.find {
                    it.id == edge.from
                }

                val toNode = graph.nodes.find {
                    it.id == edge.to
                }

                if (fromNode != null && toNode != null) {

                    val color = when (edge.color) {
                        EdgeColor.RED -> Color(0xFFEF655D)
                        EdgeColor.BLUE -> Color(0xFF399DE5)
                        EdgeColor.YELLOW -> Color(0xFFFFC83D)
                    }

                    drawLine(
                        color = color,
                        start = Offset(
                            fromNode.x * size.width,
                            fromNode.y * size.height
                        ),
                        end = Offset(
                            toNode.x * size.width,
                            toNode.y * size.height
                        ),
                        strokeWidth = 12f,
                        cap = StrokeCap.Round
                    )
                }
            }
        }

        graph.nodes.forEach { node ->

            Image(
                painter = painterResource(
                    id = node.imageRes
                ),
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .offset(
                        x = maxWidth * node.x - nodeSize / 2,
                        y = maxHeight * node.y - nodeSize / 2
                    )
                    .size(nodeSize)
            )
        }
    }
}