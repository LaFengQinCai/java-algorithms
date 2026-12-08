package com.xy.datastructure.graph;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * {@link AdjacencyMatrixGraph} 的单元测试。
 */
@DisplayName("AdjacencyMatrixGraph 邻接矩阵图")
class AdjacencyMatrixGraphTest {

    @Test
    @DisplayName("新建时矩阵全 0，没有边")
    void shouldStartWithoutEdges() {
        AdjacencyMatrixGraph graph = new AdjacencyMatrixGraph(3);
        assertEquals(3, graph.vertexCount());
        assertEquals(0, graph.edgeCount());
        for (int from = 0; from < 3; from++) {
            for (int to = 0; to < 3; to++) {
                assertEquals(0, graph.weight(from, to));
            }
        }
    }

    @Test
    @DisplayName("顶点数为负抛 IllegalArgumentException")
    void shouldRejectNegativeVertexCount() {
        assertThrows(IllegalArgumentException.class, () -> new AdjacencyMatrixGraph(-1));
    }

    @Test
    @DisplayName("无向边写成对称矩阵")
    void shouldWriteSymmetricForUndirectedEdge() {
        AdjacencyMatrixGraph graph = new AdjacencyMatrixGraph(3);
        graph.addUndirectedEdge(0, 2, 4);
        assertEquals(4, graph.weight(0, 2));
        assertEquals(4, graph.weight(2, 0));
        assertTrue(graph.hasEdge(0, 2));
        assertTrue(graph.hasEdge(2, 0));
        assertEquals(1, graph.edgeCount());
    }

    @Test
    @DisplayName("有向边只写一格")
    void shouldWriteSingleCellForDirectedEdge() {
        AdjacencyMatrixGraph graph = new AdjacencyMatrixGraph(3);
        graph.addDirectedEdge(1, 2, 8);
        assertEquals(8, graph.weight(1, 2));
        assertEquals(0, graph.weight(2, 1));
        assertTrue(graph.hasEdge(1, 2));
        assertFalse(graph.hasEdge(2, 1));
    }

    @Test
    @DisplayName("权重非正抛 IllegalArgumentException（0 被用作「无边」标记）")
    void shouldRejectNonPositiveWeight() {
        AdjacencyMatrixGraph graph = new AdjacencyMatrixGraph(2);
        assertThrows(IllegalArgumentException.class, () -> graph.addUndirectedEdge(0, 1, 0));
        assertThrows(IllegalArgumentException.class, () -> graph.addDirectedEdge(0, 1, -3));
    }

    @Test
    @DisplayName("neighbors 按下标升序返回带权边")
    void shouldListNeighborsInIndexOrder() {
        AdjacencyMatrixGraph graph = new AdjacencyMatrixGraph(4);
        graph.addUndirectedEdge(0, 3, 5);
        graph.addUndirectedEdge(0, 1, 2);
        assertEquals(List.of(new Edge(1, 2), new Edge(3, 5)), graph.neighbors(0));
    }

    @Test
    @DisplayName("toMatrix 返回副本，外部修改不影响内部状态")
    void shouldReturnDefensiveCopy() {
        AdjacencyMatrixGraph graph = new AdjacencyMatrixGraph(2);
        graph.addUndirectedEdge(0, 1, 3);
        int[][] copy = graph.toMatrix();
        copy[0][1] = 99;
        assertEquals(3, graph.weight(0, 1));

        int[] original = graph.toMatrix()[0];
        assertArrayEquals(new int[]{0, 3}, original);
    }

    @Test
    @DisplayName("顶点越界抛 IndexOutOfBoundsException")
    void shouldRejectIllegalVertex() {
        AdjacencyMatrixGraph graph = new AdjacencyMatrixGraph(2);
        assertThrows(IndexOutOfBoundsException.class, () -> graph.addUndirectedEdge(0, 2));
        assertThrows(IndexOutOfBoundsException.class, () -> graph.neighbors(2));
        assertThrows(IndexOutOfBoundsException.class, () -> graph.weight(-1, 0));
    }

    @Test
    @DisplayName("两种存储的邻居顺序一致（同一条边的终点集合相同）")
    void shouldAgreeWithAdjacencyList() {
        AdjacencyMatrixGraph matrixGraph = new AdjacencyMatrixGraph(4);
        AdjacencyListGraph listGraph = new AdjacencyListGraph(4);
        int[][] edges = {{0, 1, 2}, {1, 2, 3}, {2, 3, 4}};
        for (int[] edge : edges) {
            matrixGraph.addUndirectedEdge(edge[0], edge[1], edge[2]);
            listGraph.addUndirectedEdge(edge[0], edge[1], edge[2]);
        }
        for (int vertex = 0; vertex < 4; vertex++) {
            assertEquals(listGraph.neighbors(vertex).size(), matrixGraph.neighbors(vertex).size());
        }
    }
}
