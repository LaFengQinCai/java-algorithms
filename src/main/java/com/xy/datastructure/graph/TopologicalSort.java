package com.xy.datastructure.graph;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.List;

/**
 * 有向无环图（DAG）的拓扑排序。
 *
 * <p>拓扑序的含义：把所有顶点排成一行，使得每条有向边都从左指向右。典型场景是
 * 任务调度（前置依赖）、课程表、编译顺序。
 *
 * <p>两种写法：
 * <ul>
 *   <li><b>Kahn（BFS）</b>：统计每个点的入度，入度为 0 的入队；每次弹出一个点，
 *       把它所有邻居的入度减 1，减到 0 就入队。若最终处理的点数不足 V，说明有环。</li>
 *   <li><b>DFS 逆后序</b>：深度优先遍历，在「回溯时」把顶点加入结果，最后整体反转。</li>
 * </ul>
 *
 * <p>复杂度 O(V + E)。
 */
public final class TopologicalSort {

    private static final int WHITE = 0;

    private static final int GRAY = 1;

    private static final int BLACK = 2;

    private TopologicalSort() {
    }

    /**
     * Kahn 算法求拓扑序。
     *
     * @param graph 有向图
     * @return 一个合法的拓扑序
     * @throws IllegalStateException 图中有环时抛出
     */
    public static int[] kahn(Graph graph) {
        int vertexCount = graph.vertexCount();
        int[] inDegree = new int[vertexCount];
        for (int vertex = 0; vertex < vertexCount; vertex++) {
            for (Edge edge : graph.neighbors(vertex)) {
                inDegree[edge.to()]++;
            }
        }

        Deque<Integer> queue = new ArrayDeque<>();
        for (int vertex = 0; vertex < vertexCount; vertex++) {
            if (inDegree[vertex] == 0) {
                queue.offer(vertex);
            }
        }

        int[] order = new int[vertexCount];
        int index = 0;
        while (!queue.isEmpty()) {
            int vertex = queue.poll();
            order[index++] = vertex;
            for (Edge edge : graph.neighbors(vertex)) {
                if (--inDegree[edge.to()] == 0) {
                    queue.offer(edge.to());
                }
            }
        }
        if (index != vertexCount) {
            throw new IllegalStateException("图中有环，不存在拓扑序（只排出了 " + index + "/" + vertexCount + " 个顶点）");
        }
        return order;
    }

    /**
     * DFS 逆后序求拓扑序。
     *
     * @param graph 有向图
     * @return 一个合法的拓扑序
     * @throws IllegalStateException 图中有环时抛出
     */
    public static List<Integer> dfsOrder(Graph graph) {
        int vertexCount = graph.vertexCount();
        int[] color = new int[vertexCount];
        List<Integer> postOrder = new ArrayList<>(vertexCount);
        for (int vertex = 0; vertex < vertexCount; vertex++) {
            if (color[vertex] == WHITE) {
                dfs(graph, vertex, color, postOrder);
            }
        }
        Collections.reverse(postOrder);
        return postOrder;
    }

    /**
     * 判断有向图是否有环。
     *
     * @param graph 有向图
     * @return 有环返回 {@code true}
     */
    public static boolean hasCycle(Graph graph) {
        int vertexCount = graph.vertexCount();
        int[] inDegree = new int[vertexCount];
        for (int vertex = 0; vertex < vertexCount; vertex++) {
            for (Edge edge : graph.neighbors(vertex)) {
                inDegree[edge.to()]++;
            }
        }
        Deque<Integer> queue = new ArrayDeque<>();
        for (int vertex = 0; vertex < vertexCount; vertex++) {
            if (inDegree[vertex] == 0) {
                queue.offer(vertex);
            }
        }
        int processed = 0;
        while (!queue.isEmpty()) {
            int vertex = queue.poll();
            processed++;
            for (Edge edge : graph.neighbors(vertex)) {
                if (--inDegree[edge.to()] == 0) {
                    queue.offer(edge.to());
                }
            }
        }
        return processed != vertexCount;
    }

    /**
     * 三色标记 DFS 后序。
     *
     * <p>为什么不能只用 visited：DFS 只在「进入」时标记，环里的顶点依然各访问一次，
     * 靠「访问数不足 V」判断不出环。必须区分三种状态——白（未访问）、
     * 灰（在当前递归栈上）、黑（已处理完）。若某条边指向灰色顶点，说明回到了自己的祖先，
     * 这就是环。
     */
    private static void dfs(Graph graph, int vertex, int[] color, List<Integer> postOrder) {
        color[vertex] = GRAY;
        for (Edge edge : graph.neighbors(vertex)) {
            int to = edge.to();
            if (color[to] == GRAY) {
                throw new IllegalStateException("图中有环，不存在拓扑序");
            }
            if (color[to] == WHITE) {
                dfs(graph, to, color, postOrder);
            }
        }
        color[vertex] = BLACK;
        postOrder.add(vertex);
    }
}
