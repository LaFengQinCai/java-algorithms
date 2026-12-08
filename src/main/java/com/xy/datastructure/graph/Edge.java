package com.xy.datastructure.graph;

/**
 * 图中的一条边（或邻接表中的一项）。
 *
 * <p>用 {@code record} 而不是普通类：它天然是不可变数据载体，编译器会自动生成
 * 构造器、访问器、{@code equals}/{@code hashCode}/{@code toString}，正好符合「边」的语义。
 *
 * @param to     边的终点（邻接表里存的是「从当前顶点出发能到哪」）
 * @param weight 权重，无权图统一用 1
 */
public record Edge(int to, int weight) {

    /**
     * 创建权重为 1 的边。
     *
     * @param to 终点
     */
    public Edge(int to) {
        this(to, 1);
    }
}
