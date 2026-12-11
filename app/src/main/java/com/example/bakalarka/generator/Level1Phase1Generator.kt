package com.example.bakalarka.generator

import com.example.bakalarka.engine.Graph
import com.example.bakalarka.engine.EdgeColor

data class GeneratedLevel(
    val nodeIds: List<Int>,
    val correctColors: List<EdgeColor>
)

object Level1Phase1Generator {

    fun generateLevel(graph: Graph, routeLength: Int): GeneratedLevel? {

        var level: GeneratedLevel? = null
        var attempts = 0

        while (level == null && attempts < 5000) {
            level = generateRandomRoute(graph, routeLength)
            attempts++
        }

        return level
    }

    private fun generateRandomRoute(graph: Graph, routeLength: Int): GeneratedLevel? {

        val startNode = graph.nodes.random().id
        val nodeIds = mutableListOf(startNode)
        val colors = mutableListOf<EdgeColor>()
        val usedEdges = mutableSetOf<Pair<Int, Int>>()

        repeat(routeLength) {

            val currentNode = nodeIds.last()

            val possibleEdges = graph.edges.filter { edge ->
                val isConnected = edge.from == currentNode || edge.to == currentNode

                val nextNode = if (edge.from == currentNode) {
                    edge.to
                } else {
                    edge.from
                }

                val edgeKey = minOf(currentNode, nextNode) to maxOf(currentNode, nextNode)

                isConnected && edgeKey !in usedEdges
            }

            if (possibleEdges.isEmpty()) return null

            val selectedEdge = possibleEdges.random()

            val nextNode = if (selectedEdge.from == currentNode) {
                selectedEdge.to
            } else {
                selectedEdge.from
            }

            val edgeKey = minOf(currentNode, nextNode) to maxOf(currentNode, nextNode)

            usedEdges.add(edgeKey)
            nodeIds.add(nextNode)
            colors.add(selectedEdge.color)
        }

        return GeneratedLevel(
            nodeIds = nodeIds,
            correctColors = colors
        )
    }
}
