package com.xy.datastructure.graph;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;

/**
 * 图的遍历：BFS 与 DFS，以及两个常用派生用途。
 *
 * <p>两者骨架一样（标记访问、扩展邻居），差别只在扩展顺序：
 * <ul>
 *   <li><b>BFS</b> 用队列，按「离起点几步」逐层扩展，所以第一次到达某点一定是最短路径（无权图）。</li>
 *   <li><b>DFS</b> 用栈（或递归），一条路走到黑再回退，适合连通性、环检测、拓扑排序。</li>
 * </ul>
 *
 * <p>复杂度都是 O(V + E)（邻接表）或 O(V²)（邻接矩阵，因为遍历邻居要扫整行）。
 */
public final class GraphTraversal {

    private GraphTraversal() {
    }

    /**
     * 广度优先遍历，返回访问顺序。
     *
     * @param graph 图
     * @param start 起点
     * @return 从起点可达的顶点访问顺序
     * @throws IndexOutOfBoundsException 起点越界时抛出
     */
    public static List<Integer> bfs(Graph graph, int start) {
        boolean[] visited = new boolean[graph.vertexCount()];
        Deque<Integer> queue = new ArrayDeque<>();
        List<Integer> result = new ArrayList<>();
        visited[start] = true;
        queue.offer(start);
        while (!queue.isEmpty()) {
            int vertex = queue.poll();
            result.add(vertex);
            for (Edge edge : graph.neighbors(vertex)) {
                if (!visited[edge.to()]) {
                    visited[edge.to()] = true;
                    queue.offer(edge.to());
                }
            }
        }
        return result;
    }

    /**
     * 深度优先遍历（递归版），返回访问顺序。
     *
     * @param graph 图
     * @param start 起点
     * @return 从起点可达的顶点访问顺序
     */
    public static List<Integer> dfs(Graph graph, int start) {
        boolean[] visited = new boolean[graph.vertexCount()];
        List<Integer> result = new ArrayList<>();
        dfs(graph, start, visited, result);
        return result;
    }

    /**
     * 深度优先遍历（迭代版）。可达集合与递归版一致，但<b>访问顺序可能不同</b>：
     * 栈的后进先出会改变同层邻居的扩展次序，想复刻递归顺序得把邻居逆序压栈并处理重复入栈。
     *
     * @param graph 图
     * @param start 起点
     * @return 从起点可达的顶点访问顺序
     */
    public static List<Integer> dfsIterative(Graph graph, int start) {
        boolean[] visited = new boolean[graph.vertexCount()];
        List<Integer> result = new ArrayList<>();
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(start);
        while (!stack.isEmpty()) {
            int vertex = stack.pop();
            if (visited[vertex]) {
                continue;
            }
            visited[vertex] = true;
            result.add(vertex);
            List<Edge> neighbors = graph.neighbors(vertex);
            for (int i = neighbors.size() - 1; i >= 0; i--) {
                int to = neighbors.get(i).to();
                if (!visited[to]) {
                    stack.push(to);
                }
            }
        }
        return result;
    }

    /**
     * 无权图单源最短距离（边数），BFS 逐层推进。
     *
     * @param graph 图
     * @param start 起点
     * @return 长度为 V 的数组，{@code result[i]} 是起点到 i 的最少边数，不可达为 -1
     */
    public static int[] distancesUnweighted(Graph graph, int start) {
        int[] distance = new int[graph.vertexCount()];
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

    /**
     * 求无向图的连通分量。
     *
     * @param graph 无向图
     * @return 每个分量是一个顶点列表；孤立顶点自成一个分量
     */
    public static List<List<Integer>> connectedComponents(Graph graph) {
        boolean[] visited = new boolean[graph.vertexCount()];
        List<List<Integer>> components = new ArrayList<>();
        for (int vertex = 0; vertex < graph.vertexCount(); vertex++) {
            if (!visited[vertex]) {
                List<Integer> component = new ArrayList<>();
                dfs(graph, vertex, visited, component);
                components.add(component);
            }
        }
        return components;
    }

    private static void dfs(Graph graph, int vertex, boolean[] visited, List<Integer> result) {
        if (visited[vertex]) {
            return;
        }
        visited[vertex] = true;
        result.add(vertex);
        for (Edge edge : graph.neighbors(vertex)) {
            dfs(graph, edge.to(), visited, result);
        }
    }
}
