package com.xy.datastructure.graph;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * {@link TopologicalSort} 的单元测试。
 */
@DisplayName("TopologicalSort 拓扑排序")
class TopologicalSortTest {

    /** 课程表式 DAG：5→2→3→1，5→0，4→0、4→1。 */
    private static AdjacencyListGraph sampleDag() {
        AdjacencyListGraph graph = new AdjacencyListGraph(6);
        graph.addDirectedEdge(5, 2);
        graph.addDirectedEdge(5, 0);
        graph.addDirectedEdge(4, 0);
        graph.addDirectedEdge(4, 1);
        graph.addDirectedEdge(2, 3);
        graph.addDirectedEdge(3, 1);
        return graph;
    }

    @Test
    @DisplayName("Kahn 算法给出合法拓扑序")
    void shouldProduceValidOrderWithKahn() {
        AdjacencyListGraph graph = sampleDag();
        int[] order = TopologicalSort.kahn(graph);
        assertEquals(6, order.length);
        assertValidOrder(graph, order);
    }

    @Test
    @DisplayName("DFS 逆后序也给出合法拓扑序")
    void shouldProduceValidOrderWithDfs() {
        AdjacencyListGraph graph = sampleDag();
        List<Integer> order = TopologicalSort.dfsOrder(graph);
        assertEquals(6, order.size());
        assertValidListOrder(graph, order);
    }

    @Test
    @DisplayName("有向无环图没有环")
    void shouldDetectNoCycleInDag() {
        assertFalse(TopologicalSort.hasCycle(sampleDag()));
    }

    @Test
    @DisplayName("有环时 Kahn 抛 IllegalStateException")
    void shouldThrowOnCycle() {
        AdjacencyListGraph graph = new AdjacencyListGraph(3);
        graph.addDirectedEdge(0, 1);
        graph.addDirectedEdge(1, 2);
        graph.addDirectedEdge(2, 0);

        assertTrue(TopologicalSort.hasCycle(graph));
        assertThrows(IllegalStateException.class, () -> TopologicalSort.kahn(graph));
        assertThrows(IllegalStateException.class, () -> TopologicalSort.dfsOrder(graph));
    }

    @Test
    @DisplayName("自环也算环")
    void shouldTreatSelfLoopAsCycle() {
        AdjacencyListGraph graph = new AdjacencyListGraph(2);
        graph.addDirectedEdge(0, 0);
        graph.addDirectedEdge(0, 1);
        assertTrue(TopologicalSort.hasCycle(graph));
    }

    @Test
    @DisplayName("单顶点图")
    void shouldHandleSingleVertex() {
        AdjacencyListGraph graph = new AdjacencyListGraph(1);
        assertEquals(1, TopologicalSort.kahn(graph).length);
        assertEquals(List.of(0), TopologicalSort.dfsOrder(graph));
        assertFalse(TopologicalSort.hasCycle(graph));
    }

    @Test
    @DisplayName("互不相连的 DAG 也能整体排序")
    void shouldHandleDisconnectedDag() {
        AdjacencyListGraph graph = new AdjacencyListGraph(4);
        graph.addDirectedEdge(0, 1);
        graph.addDirectedEdge(2, 3);
        int[] order = TopologicalSort.kahn(graph);
        assertEquals(4, order.length);
        assertValidOrder(graph, order);
    }

    @Test
    @DisplayName("部分顶点在环里：整体判为有环")
    void shouldDetectCycleInSubGraph() {
        AdjacencyListGraph graph = new AdjacencyListGraph(4);
        graph.addDirectedEdge(0, 1);
        graph.addDirectedEdge(1, 2);
        graph.addDirectedEdge(2, 1);
        assertTrue(TopologicalSort.hasCycle(graph));
    }

    /** 校验「每条 u→v 都满足 u 排在 v 前面」。 */
    private static void assertValidOrder(Graph graph, int[] order) {
        int[] position = new int[graph.vertexCount()];
        for (int i = 0; i < order.length; i++) {
            position[order[i]] = i;
        }
        for (int from = 0; from < graph.vertexCount(); from++) {
            for (Edge edge : graph.neighbors(from)) {
                assertTrue(position[from] < position[edge.to()],
                        "边 " + from + " -> " + edge.to() + " 的方向被违反");
            }
        }
    }

    private static void assertValidListOrder(Graph graph, List<Integer> order) {
        int[] array = new int[order.size()];
        for (int i = 0; i < order.size(); i++) {
            array[i] = order.get(i);
        }
        assertValidOrder(graph, array);
    }
}
