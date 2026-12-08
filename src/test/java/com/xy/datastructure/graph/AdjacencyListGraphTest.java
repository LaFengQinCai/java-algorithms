package com.xy.datastructure.graph;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * {@link AdjacencyListGraph} 的单元测试。
 */
@DisplayName("AdjacencyListGraph 邻接表图")
class AdjacencyListGraphTest {

    @Test
    @DisplayName("新建时只有顶点没有边")
    void shouldStartWithoutEdges() {
        AdjacencyListGraph graph = new AdjacencyListGraph(4);
        assertEquals(4, graph.vertexCount());
        assertEquals(0, graph.edgeCount());
        for (int vertex = 0; vertex < 4; vertex++) {
            assertTrue(graph.neighbors(vertex).isEmpty());
        }
    }

    @Test
    @DisplayName("顶点数为负抛 IllegalArgumentException")
    void shouldRejectNegativeVertexCount() {
        assertThrows(IllegalArgumentException.class, () -> new AdjacencyListGraph(-1));
    }

    @Test
    @DisplayName("无向边在两个顶点各挂一项，边数只算一次")
    void shouldAddUndirectedEdge() {
        AdjacencyListGraph graph = new AdjacencyListGraph(3);
        graph.addUndirectedEdge(0, 1);
        assertEquals(1, graph.edgeCount());
        assertTrue(graph.hasEdge(0, 1));
        assertTrue(graph.hasEdge(1, 0));
        assertEquals(List.of(new Edge(1, 1)), graph.neighbors(0));
        assertEquals(List.of(new Edge(0, 1)), graph.neighbors(1));
    }

    @Test
    @DisplayName("有向边只在起点一侧挂项")
    void shouldAddDirectedEdge() {
        AdjacencyListGraph graph = new AdjacencyListGraph(3);
        graph.addDirectedEdge(0, 1, 5);
        assertEquals(1, graph.edgeCount());
        assertTrue(graph.hasEdge(0, 1));
        assertFalse(graph.hasEdge(1, 0));
        assertTrue(graph.neighbors(1).isEmpty());
    }

    @Test
    @DisplayName("neighbors 返回的值不可修改")
    void shouldReturnUnmodifiableNeighbors() {
        AdjacencyListGraph graph = new AdjacencyListGraph(2);
        graph.addUndirectedEdge(0, 1);
        List<Edge> neighbors = graph.neighbors(0);
        assertThrows(UnsupportedOperationException.class, () -> neighbors.add(new Edge(1)));
    }

    @Test
    @DisplayName("邻接矩阵视图：无向图对称，多重边取最小权重")
    void shouldConvertToAdjacencyMatrix() {
        AdjacencyListGraph graph = new AdjacencyListGraph(3);
        graph.addUndirectedEdge(0, 1, 7);
        graph.addUndirectedEdge(0, 1, 3);
        graph.addDirectedEdge(0, 2, 9);

        int[][] matrix = graph.toAdjacencyMatrix();
        assertEquals(3, matrix[0][1], "同一对顶点多条边时取最小值");
        assertEquals(3, matrix[1][0]);
        assertEquals(9, matrix[0][2]);
        assertEquals(0, matrix[2][0], "有向边不会反向出现");
    }

    @Test
    @DisplayName("顶点越界抛 IndexOutOfBoundsException")
    void shouldRejectIllegalVertex() {
        AdjacencyListGraph graph = new AdjacencyListGraph(2);
        assertThrows(IndexOutOfBoundsException.class, () -> graph.addUndirectedEdge(0, 2));
        assertThrows(IndexOutOfBoundsException.class, () -> graph.neighbors(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> graph.hasEdge(0, 5));
    }

    @Test
    @DisplayName("允许自环与平行边")
    void shouldAllowSelfLoopAndParallelEdges() {
        AdjacencyListGraph graph = new AdjacencyListGraph(2);
        graph.addUndirectedEdge(0, 0);
        graph.addUndirectedEdge(0, 1);
        graph.addUndirectedEdge(0, 1);
        assertEquals(3, graph.edgeCount());
        assertEquals(4, graph.neighbors(0).size());
    }
}
