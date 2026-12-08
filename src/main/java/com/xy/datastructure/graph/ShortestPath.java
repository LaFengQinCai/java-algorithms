package com.xy.datastructure.graph;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Deque;
import java.util.List;
import java.util.PriorityQueue;

/**
 * 三种最短路算法。
 *
 * <p>怎么选：
 * <ul>
 *   <li><b>Dijkstra</b>：单源、边权<b>非负</b>。用优先队列每次取当前最近的点扩展，
 *       O((V+E) log V)。这里的堆直接用 JDK 的 {@code PriorityQueue}
 *       （自己的实现在 {@code datastructure.heap}）。</li>
 *   <li><b>Bellman-Ford</b>：单源、允许<b>负权</b>，还能检测负权环。
 *       对每条边松弛 V-1 轮，O(V·E)。</li>
 *   <li><b>Floyd-Warshall</b>：<b>全源</b>最短路，动态规划，
 *       {@code dist[i][j] = min(dist[i][j], dist[i][k] + dist[k][j])}，O(V³)。
 *       允许负权，但不能有负权环。</li>
 * </ul>
 *
 * <p>不可达统一用 {@link #INF} 表示（而不是 {@code Integer.MAX_VALUE}，
 * 避免相加时溢出变成负数）。
 */
public final class ShortestPath {

    /** 表示「不可达」。</p> */
    public static final int INF = Integer.MAX_VALUE / 2;

    private ShortestPath() {
    }

    /**
     * Dijkstra 单源最短路。
     *
     * @param graph 图
     * @param start 起点
     * @return 距离数组，不可达为 {@link #INF}
     * @throws IllegalArgumentException 存在负权边时抛出
     */
    public static int[] dijkstra(Graph graph, int start) {
        for (int vertex = 0; vertex < graph.vertexCount(); vertex++) {
            for (Edge edge : graph.neighbors(vertex)) {
                if (edge.weight() < 0) {
                    throw new IllegalArgumentException("Dijkstra 不支持负权边，请改用 bellmanFord");
                }
            }
        }

        int vertexCount = graph.vertexCount();
        int[] distance = new int[vertexCount];
        Arrays.fill(distance, INF);
        distance[start] = 0;

        PriorityQueue<int[]> heap = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        heap.offer(new int[]{0, start});
        while (!heap.isEmpty()) {
            int[] current = heap.poll();
            int currentDistance = current[0];
            int vertex = current[1];
            if (currentDistance > distance[vertex]) {
                continue;
            }
            for (Edge edge : graph.neighbors(vertex)) {
                int candidate = currentDistance + edge.weight();
                if (candidate < distance[edge.to()]) {
                    distance[edge.to()] = candidate;
                    heap.offer(new int[]{candidate, edge.to()});
                }
            }
        }
        return distance;
    }

    /**
     * Bellman-Ford 单源最短路，支持负权边。
     *
     * @param vertexCount 顶点数
     * @param edges       边列表，每个元素是 {@code {from, to, weight}}
     * @param start       起点
     * @return 距离数组，不可达为 {@link #INF}
     * @throws IllegalStateException 存在负权环时抛出
     */
    public static int[] bellmanFord(int vertexCount, List<int[]> edges, int start) {
        int[] distance = new int[vertexCount];
        Arrays.fill(distance, INF);
        distance[start] = 0;

        for (int round = 0; round < vertexCount - 1; round++) {
            boolean updated = false;
            for (int[] edge : edges) {
                int from = edge[0];
                int to = edge[1];
                int weight = edge[2];
                if (distance[from] != INF && distance[from] + weight < distance[to]) {
                    distance[to] = distance[from] + weight;
                    updated = true;
                }
            }
            if (!updated) {
                break;
            }
        }

        for (int[] edge : edges) {
            if (distance[edge[0]] != INF && distance[edge[0]] + edge[2] < distance[edge[1]]) {
                throw new IllegalStateException("图中存在负权环，最短路径不存在");
            }
        }
        return distance;
    }

    /**
     * Floyd-Warshall 全源最短路。
     *
     * @param weightMatrix 权重矩阵，{@code 0} 表示无边（对角线除外）
     * @return 全源距离矩阵，不可达为 {@link #INF}
     */
    public static int[][] floydWarshall(int[][] weightMatrix) {
        int vertexCount = weightMatrix.length;
        int[][] distance = new int[vertexCount][vertexCount];
        for (int from = 0; from < vertexCount; from++) {
            for (int to = 0; to < vertexCount; to++) {
                if (from == to) {
                    distance[from][to] = 0;
                } else {
                    distance[from][to] = weightMatrix[from][to] == 0 ? INF : weightMatrix[from][to];
                }
            }
        }
        for (int mid = 0; mid < vertexCount; mid++) {
            for (int from = 0; from < vertexCount; from++) {
                if (distance[from][mid] == INF) {
                    continue;
                }
                for (int to = 0; to < vertexCount; to++) {
                    if (distance[mid][to] == INF) {
                        continue;
                    }
                    int candidate = distance[from][mid] + distance[mid][to];
                    if (candidate < distance[from][to]) {
                        distance[from][to] = candidate;
                    }
                }
            }
        }
        return distance;
    }

    /**
     * 无权图单源最短（按边数），内部就是 BFS。
     *
     * @param graph 图
     * @param start 起点
     * @return 边数距离数组，不可达为 -1
     */
    public static int[] unweighted(Graph graph, int start) {
        int vertexCount = graph.vertexCount();
        int[] distance = new int[vertexCount];
        Arrays.fill(distance, -1);
        Deque<Integer> queue = new ArrayDeque<>();
        distance[start] = 0;
        queue.offer(start);
        while (!queue.isEmpty()) {
            int vertex = queue.poll();
            for (Edge edge : graph.neighbors(vertex)) {
                if (distance[edge.to()] == -1) {
                    distance[edge.to()] = distance[vertex] + 1;
                    queue.offer(edge.to());
                }
            }
        }
        return distance;
    }
}
