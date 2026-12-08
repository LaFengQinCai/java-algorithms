package com.xy.datastructure.graph;

import com.xy.datastructure.disjointset.DisjointSet;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

/**
 * 最小生成树（MST）的两种算法。
 *
 * <p>前提：无向连通带权图。目标是在所有顶点都连通的前提下，让选中的边权和最小，
 * 结果一定恰好是 V-1 条边且没有环。
 *
 * <p>两种算法都是贪心，区别在于「按什么顺序考虑边」：
 * <ul>
 *   <li><b>Kruskal</b>：把所有边按权重升序排序，依次尝试加入，用并查集判断两端是否已连通，
 *       会成环就丢弃。复杂度 O(E log E)，<b>稀疏图</b>首选。</li>
 *   <li><b>Prim</b>：从一个顶点出发，每次把「连接已选集合与未选集合」的最小边拉进来。
 *       复杂度 O(E log V)，<b>稠密图</b>更合适。</li>
 * </ul>
 *
 * <p>两者结果的总权值一定相同（MST 的权值唯一，但具体边集可能不唯一）。
 */
public final class MinimumSpanningTree {

    /**
     * 生成树里的一条边，带起点信息，便于直接输出结果。
     *
     * @param from   起点
     * @param to     终点
     * @param weight 权重
     */
    public record MstEdge(int from, int to, int weight) {
    }

    private MinimumSpanningTree() {
    }

    /**
     * Kruskal 算法。
     *
     * @param vertexCount 顶点数
     * @param edges       候选边
     * @return 最小生成树的边（图不连通时返回最小生成森林）
     */
    public static List<MstEdge> kruskal(int vertexCount, List<MstEdge> edges) {
        List<MstEdge> sorted = new ArrayList<>(edges);
        sorted.sort(Comparator.comparingInt(MstEdge::weight));

        DisjointSet set = new DisjointSet(vertexCount);
        List<MstEdge> result = new ArrayList<>();
        for (MstEdge edge : sorted) {
            if (set.union(edge.from(), edge.to())) {
                result.add(edge);
                if (result.size() == vertexCount - 1) {
                    break;
                }
            }
        }
        return result;
    }

    /**
     * Prim 算法。
     *
     * @param graph 无向带权图
     * @return 最小生成树的边（图不连通时返回最小生成森林）
     */
    public static List<MstEdge> prim(Graph graph) {
        int vertexCount = graph.vertexCount();
        if (vertexCount == 0) {
            return new ArrayList<>();
        }
        boolean[] inMst = new boolean[vertexCount];
        List<MstEdge> result = new ArrayList<>();
        // 堆元素：{weight, to, from}
        PriorityQueue<int[]> heap = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));

        for (int start = 0; start < vertexCount; start++) {
            if (inMst[start]) {
                continue;
            }
            inMst[start] = true;
            for (Edge edge : graph.neighbors(start)) {
                heap.offer(new int[]{edge.weight(), edge.to(), start});
            }
            while (!heap.isEmpty()) {
                int[] current = heap.poll();
                int to = current[1];
                if (inMst[to]) {
                    continue;
                }
                inMst[to] = true;
                result.add(new MstEdge(current[2], to, current[0]));
                for (Edge edge : graph.neighbors(to)) {
                    if (!inMst[edge.to()]) {
                        heap.offer(new int[]{edge.weight(), edge.to(), to});
                    }
                }
            }
        }
        return result;
    }

    /**
     * 计算边集总权值。
     *
     * @param edges 边集
     * @return 权重之和
     */
    public static int totalWeight(List<MstEdge> edges) {
        int total = 0;
        for (MstEdge edge : edges) {
            total += edge.weight();
        }
        return total;
    }
}
