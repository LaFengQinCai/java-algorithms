package com.xy.datastructure.graph;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * {@link GraphTraversal} 的单元测试。
 *
 * <p>基准图（无向）：
 * <pre>
 * 0 — 1 — 3 — 4
 *  \     /
 *   — 2 —        5 是孤立顶点
 * </pre>
 * 即边集 {(0,1), (0,2), (1,3), (2,3), (3,4)}，顶点 5 孤立。
 */
@DisplayName("GraphTraversal 图遍历")
class GraphTraversalTest {

    private static AdjacencyListGraph sampleGraph() {
        AdjacencyListGraph graph = new AdjacencyListGraph(6);
        graph.addUndirectedEdge(0, 1);
        graph.addUndirectedEdge(0, 2);
        graph.addUndirectedEdge(1, 3);
        graph.addUndirectedEdge(2, 3);
        graph.addUndirectedEdge(3, 4);
        return graph;
    }

    @Test
    @DisplayName("BFS 按层扩展，顺序确定")
    void shouldBfsByLevel() {
        assertEquals(List.of(0, 1, 2, 3, 4), GraphTraversal.bfs(sampleGraph(), 0));
    }

    @Test
    @DisplayName("DFS 递归版一条路走到黑")
    void shouldDfsDeepFirst() {
        assertEquals(List.of(0, 1, 3, 2, 4), GraphTraversal.dfs(sampleGraph(), 0));
    }

    @Test
    @DisplayName("DFS 迭代版可达集合与递归版一致（顺序可以不同）")
    void shouldAgreeOnReachableSetBetweenDfsVariants() {
        List<Integer> recursive = GraphTraversal.dfs(sampleGraph(), 0);
        List<Integer> iterative = GraphTraversal.dfsIterative(sampleGraph(), 0);
        assertEquals(recursive.size(), iterative.size());
        assertEquals(new HashSet<>(recursive), new HashSet<>(iterative));
        assertEquals(0, iterative.get(0), "起点必须第一个被访问");
    }

    @Test
    @DisplayName("无权最短距离：BFS 第一次到达即最短")
    void shouldComputeUnweightedDistances() {
        assertArrayEquals(new int[]{0, 1, 1, 2, 3, -1},
                GraphTraversal.distancesUnweighted(sampleGraph(), 0));
    }

    @Test
    @DisplayName("连通分量：孤立顶点自成一个分量")
    void shouldFindConnectedComponents() {
        List<List<Integer>> components = GraphTraversal.connectedComponents(sampleGraph());
        assertEquals(2, components.size());
        assertEquals(Set.of(0, 1, 2, 3, 4), new HashSet<>(components.get(0)));
        assertEquals(List.of(5), components.get(1));
    }

    @Test
    @DisplayName("只有一个顶点的图")
    void shouldHandleSingleVertex() {
        AdjacencyListGraph graph = new AdjacencyListGraph(1);
        assertEquals(List.of(0), GraphTraversal.bfs(graph, 0));
        assertEquals(List.of(0), GraphTraversal.dfs(graph, 0));
        assertArrayEquals(new int[]{0}, GraphTraversal.distancesUnweighted(graph, 0));
        assertEquals(1, GraphTraversal.connectedComponents(graph).size());
    }

    @Test
    @DisplayName("有向图：只沿出边方向可达")
    void shouldRespectDirection() {
        AdjacencyListGraph graph = new AdjacencyListGraph(4);
        graph.addDirectedEdge(0, 1);
        graph.addDirectedEdge(1, 2);
        graph.addDirectedEdge(3, 0);
        assertEquals(List.of(0, 1, 2), GraphTraversal.bfs(graph, 0));
        assertArrayEquals(new int[]{0, 1, 2, -1},
                GraphTraversal.distancesUnweighted(graph, 0));
        assertEquals(List.of(3, 0, 1, 2), GraphTraversal.bfs(graph, 3));
    }

    @Test
    @DisplayName("邻接矩阵图与邻接表图的遍历结果一致")
    void shouldAgreeBetweenGraphImplementations() {
        AdjacencyMatrixGraph matrix = new AdjacencyMatrixGraph(6);
        matrix.addUndirectedEdge(0, 1);
        matrix.addUndirectedEdge(0, 2);
        matrix.addUndirectedEdge(1, 3);
        matrix.addUndirectedEdge(2, 3);
        matrix.addUndirectedEdge(3, 4);

        assertEquals(GraphTraversal.bfs(sampleGraph(), 0), GraphTraversal.bfs(matrix, 0));
        assertArrayEquals(GraphTraversal.distancesUnweighted(sampleGraph(), 0),
                GraphTraversal.distancesUnweighted(matrix, 0));
        assertEquals(2, GraphTraversal.connectedComponents(matrix).size());
        assertTrue(GraphTraversal.bfs(matrix, 5).size() == 1);
    }
}
