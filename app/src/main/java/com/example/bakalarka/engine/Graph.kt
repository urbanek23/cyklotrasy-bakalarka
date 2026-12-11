package com.example.bakalarka.engine

enum class EdgeColor {
    RED,
    BLUE,
    YELLOW
}

data class GraphNode(
    val id: Int,
    val x: Float,
    val y: Float,
    val imageRes: Int
)

data class GraphEdge(
    val from: Int,
    val to: Int,
    val color: EdgeColor
)

data class Graph(
    val nodes: List<GraphNode>,
    val edges: List<GraphEdge>
)