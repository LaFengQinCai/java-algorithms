package com.xy.datastructure.graph;

import java.util.List;

/**
 * 图的只读视图。
 *
 * <p>定义成接口的好处：算法（遍历、拓扑排序、最短路、最小生成树）只依赖这几个读操作，
 * 于是同一套算法既能跑在 {@link AdjacencyListGraph} 上，也能跑在
 * {@link AdjacencyMatrixGraph} 上，不用写两遍。
 *
 * <p>顶点用 {@code [0, vertexCount)} 的整数表示。
 */
public interface Graph {

    /**
     * 顶点数。
     *
     * @return 顶点个数
     */
    int vertexCount();

    /**
     * 边数。
     *
     * @return 边的条数（无向图的一条边只算一次）
     */
    int edgeCount();

    /**
     * 顶点 v 的全部出边（无向图则是全部相邻边）。
     *
     * @param vertex 顶点下标
     * @return 边列表；无相邻边时返回空列表
     * @throws IndexOutOfBoundsException 顶点下标越界时抛出
     */
    List<Edge> neighbors(int vertex);

    /**
     * 顶点下标是否合法。
     *
     * @param vertex 顶点下标
     * @return 合法返回 {@code true}
     */
    default boolean hasVertex(int vertex) {
        return vertex >= 0 && vertex < vertexCount();
    }
}
