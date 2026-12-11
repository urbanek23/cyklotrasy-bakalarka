package com.example.bakalarka.generator

import com.example.bakalarka.engine.Graph
import com.example.bakalarka.engine.EdgeColor

data class Phase2Difficulty(
    val routeLength: Int,
    val missingIndices: Set<Int>
)

data class GeneratedPhase2Level(
    val nodeIds: List<Int>,
    val correctColors: List<EdgeColor>,
    val missingIndices: Set<Int>
)

data class DifficultyGroup(
    val difficulty: Phase2Difficulty,
    val taskCount: Int
)

private data class GeneratedRoute(
    val nodeIds: List<Int>,
    val correctColors: List<EdgeColor>
)

object Level1Phase2Generator {

    val phase2Difficulties = listOf(
        DifficultyGroup(
            difficulty = Phase2Difficulty(
                routeLength = 8,
                missingIndices = setOf(0, 1, 2, 3, 4, 5, 6, 7, 8)
            ),
            taskCount = 1
        ),
        DifficultyGroup(
            difficulty = Phase2Difficulty(
                routeLength = 3,
                missingIndices = setOf(1)
            ),
            taskCount = 1
        ),

        DifficultyGroup(
            difficulty = Phase2Difficulty(
                routeLength = 5,
                missingIndices = setOf(1, 2, 4)
            ),
            taskCount = 1
        ),

        DifficultyGroup(
            difficulty = Phase2Difficulty(
                routeLength = 7,
                missingIndices = setOf(0, 1, 2, 3, 5)
            ),
            taskCount = 2
        ),

        DifficultyGroup(
            difficulty = Phase2Difficulty(
                routeLength = 8,
                missingIndices = setOf(1, 2, 3, 4, 5, 6, 8)
            ),
            taskCount = 2
        ),

        DifficultyGroup(
            difficulty = Phase2Difficulty(
                routeLength = 4,
                missingIndices = setOf(0, 1, 2, 3, 4)
            ),
            taskCount = 1
        ),

        DifficultyGroup(
            difficulty = Phase2Difficulty(
                routeLength = 8,
                missingIndices = setOf(0, 1, 2, 3, 4, 5, 6, 7, 8)
            ),
            taskCount = 1
        )
    )

    fun generatePhase2Levels(graph: Graph, difficultyGroups: List<DifficultyGroup>): List<GeneratedPhase2Level> {

        val generatedLevels = mutableListOf<GeneratedPhase2Level>()

        for (group in difficultyGroups) {
            repeat(group.taskCount) {

                var level: GeneratedPhase2Level? = null
                var attempts = 0
                val maxAttempts = 5000

                while (level == null && attempts < maxAttempts) {
                    level = generatePhase2Level(graph = graph, difficulty = group.difficulty)
                    attempts++
                }

                if (level == null) {
                    throw IllegalStateException("Nepodarilo sa vygenerovať úlohu")
                }

                generatedLevels.add(level)
            }
        }

        return generatedLevels
    }

    fun generatePhase2Level(graph: Graph, difficulty: Phase2Difficulty): GeneratedPhase2Level? {

        val route = generateRandomRoute(
            graph = graph,
            routeLength = difficulty.routeLength
        ) ?: return null

        return GeneratedPhase2Level(
            nodeIds = route.nodeIds,
            correctColors = route.correctColors,
            missingIndices = difficulty.missingIndices
        )
    }

    private fun generateRandomRoute(graph: Graph, routeLength: Int): GeneratedRoute? {

        val startNode = graph.nodes.random().id
        val nodeIds = mutableListOf(startNode)
        val correctColors = mutableListOf<EdgeColor>()
        val usedEdges = mutableSetOf<Pair<Int, Int>>()

        repeat(routeLength) {

            val currentNode = nodeIds.last()

            val availableEdges = graph.edges.filter { edge ->

                val isConnected = edge.from == currentNode || edge.to == currentNode
                val nextNode = if (edge.from == currentNode) {
                    edge.to
                } else {
                    edge.from
                }

                val edgeKey = minOf(currentNode, nextNode) to maxOf(currentNode, nextNode)

                isConnected && edgeKey !in usedEdges
            }

            if (availableEdges.isEmpty()) return null

            val selectedEdge = availableEdges.random()

            val nextNode = if (selectedEdge.from == currentNode) {
                selectedEdge.to
            } else {
                selectedEdge.from
            }

            val edgeKey = minOf(currentNode, nextNode) to maxOf(currentNode, nextNode)

            usedEdges.add(edgeKey)
            nodeIds.add(nextNode)
            correctColors.add(selectedEdge.color)
        }

        return GeneratedRoute(
            nodeIds = nodeIds,
            correctColors = correctColors
        )
    }


    fun isValidPhase2Answer(graph: Graph, stationIds: List<Int?>, level: GeneratedPhase2Level): Boolean {

        if (stationIds.size != level.correctColors.size + 1) {
            return false
        }
        if (stationIds.any { it == null }) {
            return false
        }

        val completedStations = stationIds.filterNotNull()
        val usedEdges = mutableSetOf<Pair<Int, Int>>()

        for (i in 0 until completedStations.size - 1) {

            val from = completedStations[i]
            val to = completedStations[i + 1]
            val expectedColor = level.correctColors[i]

            val edgeKey = minOf(from, to) to maxOf(from, to)

            if (edgeKey in usedEdges) {
                return false
            }

            usedEdges.add(edgeKey)

            val matchingEdge = graph.edges.any { edge ->

                val connectsNodes = (edge.from == from && edge.to == to) ||
                            (edge.from == to && edge.to == from)
                connectsNodes && edge.color == expectedColor
            }

            if (!matchingEdge) {
                return false
            }
        }

        return true
    }

}
