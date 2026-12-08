package com.xy.datastructure.graph;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * {@link ShortestPath} 的单元测试。
 *
 * <p>基准带权无向图（6 个顶点）：
 * <pre>
 * 0 -4- 1 -5- 3 -6- 5
 * |     /     |     |
 * 2   1       2     3
 * |  /       |     |
 * 2 -8- 3?  4 --10-- 2
 * </pre>
 * 边集：{(0,1,4), (0,2,2), (1,2,1), (1,3,5), (2,3,8), (2,4,10), (3,4,2), (3,5,6), (4,5,3)}
 */
@DisplayName("ShortestPath 最短路")
class ShortestPathTest {

    private static AdjacencyListGraph sampleGraph() {
        AdjacencyListGraph graph = new AdjacencyListGraph(6);
        graph.addUndirectedEdge(0, 1, 4);
        graph.addUndirectedEdge(0, 2, 2);
        graph.addUndirectedEdge(1, 2, 1);
        graph.addUndirectedEdge(1, 3, 5);
        graph.addUndirectedEdge(2, 3, 8);
        graph.addUndirectedEdge(2, 4, 10);
        graph.addUndirectedEdge(3, 4, 2);
        graph.addUndirectedEdge(3, 5, 6);
        graph.addUndirectedEdge(4, 5, 3);
        return graph;
    }

    @Test
    @DisplayName("Dijkstra 得到单源最短距离")
    void shouldRunDijkstra() {
        assertArrayEquals(new int[]{0, 3, 2, 8, 10, 13},
                ShortestPath.dijkstra(sampleGraph(), 0));
    }

    @Test
    @DisplayName("Dijkstra 从不同起点出发结果不同但对称")
    void shouldRunDijkstraFromOtherSource() {
        int[] fromZero = ShortestPath.dijkstra(sampleGraph(), 0);
        int[] fromFive = ShortestPath.dijkstra(sampleGraph(), 5);
        assertEquals(13, fromZero[5]);
        assertEquals(13, fromFive[0], "无向图里 0 到 5 与 5 到 0 距离相同");
        assertEquals(0, fromFive[5]);
    }

    @Test
    @DisplayName("不可达顶点距离为 INF")
    void shouldMarkUnreachableAsInf() {
        AdjacencyListGraph graph = new AdjacencyListGraph(3);
        graph.addUndirectedEdge(0, 1, 5);
        int[] distance = ShortestPath.dijkstra(graph, 0);
        assertEquals(0, distance[0]);
        assertEquals(5, distance[1]);
        assertEquals(ShortestPath.INF, distance[2]);
    }

    @Test
    @DisplayName("Dijkstra 遇到负权边直接拒绝")
    void shouldRejectNegativeWeightInDijkstra() {
        AdjacencyListGraph graph = new AdjacencyListGraph(2);
        graph.addDirectedEdge(0, 1, -1);
        assertThrows(IllegalArgumentException.class, () -> ShortestPath.dijkstra(graph, 0));
    }

    @Test
    @DisplayName("Bellman-Ford 能处理负权边")
    void shouldRunBellmanFordWithNegativeEdge() {
        List<int[]> edges = List.of(
                new int[]{0, 1, 4},
                new int[]{0, 2, 5},
                new int[]{1, 2, -3},
                new int[]{2, 3, 2});
        assertArrayEquals(new int[]{0, 4, 1, 3},
                ShortestPath.bellmanFord(4, edges, 0));
    }

    @Test
    @DisplayName("Bellman-Ford 与 Dijkstra 在非负图上结果一致")
    void shouldAgreeBetweenBellmanFordAndDijkstra() {
        AdjacencyListGraph graph = sampleGraph();
        List<int[]> edges = List.of(
                new int[]{0, 1, 4}, new int[]{1, 0, 4},
                new int[]{0, 2, 2}, new int[]{2, 0, 2},
                new int[]{1, 2, 1}, new int[]{2, 1, 1},
                new int[]{1, 3, 5}, new int[]{3, 1, 5},
                new int[]{2, 3, 8}, new int[]{3, 2, 8},
                new int[]{2, 4, 10}, new int[]{4, 2, 10},
                new int[]{3, 4, 2}, new int[]{4, 3, 2},
                new int[]{3, 5, 6}, new int[]{5, 3, 6},
                new int[]{4, 5, 3}, new int[]{5, 4, 3});
        assertArrayEquals(ShortestPath.dijkstra(graph, 0),
                ShortestPath.bellmanFord(6, edges, 0));
    }

    @Test
    @DisplayName("Bellman-Ford 检测负权环")
    void shouldDetectNegativeCycle() {
        List<int[]> edges = List.of(
                new int[]{0, 1, -1},
                new int[]{1, 0, -1});
        assertThrows(IllegalStateException.class,
                () -> ShortestPath.bellmanFord(2, edges, 0));
    }

    @Test
    @DisplayName("Floyd-Warshall 求出全源最短路")
    void shouldRunFloydWarshall() {
        int[][] matrix = sampleGraph().toAdjacencyMatrix();
        int[][] distance = ShortestPath.floydWarshall(matrix);

        assertEquals(0, distance[0][0]);
        assertEquals(8, distance[0][3]);
        assertEquals(13, distance[0][5]);
        assertEquals(5, distance[3][5], "3→4→5 比直连 3→5 更短");
        assertEquals(0, distance[4][4]);
    }

    @Test
    @DisplayName("Floyd-Warshall 与 Dijkstra 的单行结果一致")
    void shouldAgreeBetweenFloydAndDijkstra() {
        int[][] distance = ShortestPath.floydWarshall(sampleGraph().toAdjacencyMatrix());
        for (int start = 0; start < 6; start++) {
            assertArrayEquals(ShortestPath.dijkstra(sampleGraph(), start), distance[start],
                    "起点 " + start + " 的最短距离应一致");
        }
    }

    @Test
    @DisplayName("Floyd-Warshall 对不可达顶点给出 INF")
    void shouldMarkUnreachableInFloydWarshall() {
        int[][] matrix = new int[3][3];
        matrix[0][1] = 7;
        int[][] distance = ShortestPath.floydWarshall(matrix);
        assertEquals(7, distance[0][1]);
        assertEquals(ShortestPath.INF, distance[0][2]);
        assertEquals(ShortestPath.INF, distance[2][0]);
    }

    @Test
    @DisplayName("无权最短距就是 BFS 的层数")
    void shouldComputeUnweightedDistance() {
        AdjacencyListGraph graph = new AdjacencyListGraph(4);
        graph.addUndirectedEdge(0, 1);
        graph.addUndirectedEdge(1, 2);
        graph.addUndirectedEdge(2, 3);
        assertArrayEquals(new int[]{0, 1, 2, 3}, ShortestPath.unweighted(graph, 0));
        assertArrayEquals(new int[]{3, 2, 1, 0}, ShortestPath.unweighted(graph, 3));
    }
}
