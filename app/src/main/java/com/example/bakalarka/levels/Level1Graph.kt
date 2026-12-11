package com.example.bakalarka.levels

import com.example.bakalarka.R
import com.example.bakalarka.engine.*

val level1Graph = Graph(

    nodes = listOf(

        GraphNode(1, 0.10f, 0.20f, R.drawable.level1house),
        GraphNode(2, 0.38f, 0.20f, R.drawable.level1swing),
        GraphNode(3, 0.70f, 0.20f, R.drawable.level1icecream),

        GraphNode(4, 0.24f, 0.40f, R.drawable.level1appletree),
        GraphNode(5, 0.58f, 0.40f, R.drawable.level1bench),

        GraphNode(6, 0.10f, 0.63f, R.drawable.level1duck),
        GraphNode(7, 0.40f, 0.63f, R.drawable.level1slide),
        GraphNode(8, 0.78f, 0.63f, R.drawable.level1castle),

        GraphNode(9, 0.25f, 0.84f, R.drawable.level1fountain),
        GraphNode(10, 0.62f, 0.84f, R.drawable.level1circus)
    ),

    edges = listOf(

        GraphEdge(1, 2, EdgeColor.RED),
        GraphEdge(1, 4, EdgeColor.BLUE),

        GraphEdge(2, 4, EdgeColor.YELLOW),
        GraphEdge(2, 5, EdgeColor.RED),
        GraphEdge(2, 3, EdgeColor.RED),

        GraphEdge(4, 5, EdgeColor.BLUE),
        GraphEdge(4, 6, EdgeColor.RED),
        GraphEdge(4, 7, EdgeColor.YELLOW),

        GraphEdge(5, 3, EdgeColor.YELLOW),
        GraphEdge(5, 7, EdgeColor.BLUE),
        GraphEdge(5, 8, EdgeColor.RED),

        GraphEdge(6, 7, EdgeColor.BLUE),
        GraphEdge(6, 9, EdgeColor.YELLOW),

        GraphEdge(7, 8, EdgeColor.YELLOW),
        GraphEdge(7, 9, EdgeColor.RED),
        GraphEdge(7, 10, EdgeColor.RED),

        GraphEdge(8, 10, EdgeColor.BLUE),
        GraphEdge(9, 10, EdgeColor.YELLOW)
    )
)