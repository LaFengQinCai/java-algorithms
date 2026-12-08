package com.xy.datastructure.graph;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 邻接矩阵图。
 *
 * <p>存储结构：一个 V×V 的二维数组，{@code matrix[i][j]} 存 i 到 j 的边权，
 * 0 表示无边（因此本实现要求权重必须为正数）。
 *
 * <p>适合<b>稠密图</b>，或者需要频繁判断「两点之间有没有边」的场景——那是 O(1) 的。
 * 代价是空间固定 O(V²)，哪怕只连了几条边也要占满整个矩阵；而且遍历某个顶点的邻居
 * 要扫一整行，O(V)，比邻接表慢。
 *
 * <p>无向图会把矩阵写成对称形式。
 */
public class AdjacencyMatrixGraph implements Graph {

    /** 0 表示没有边。 */
    private static final int NO_EDGE = 0;

    private final int[][] matrix;

    /** 边数：无向图的一条边只算一次。 */
    private int edgeCount;

    /**
     * 创建只有顶点、没有边的图。
     *
     * @param vertexCount 顶点数
     * @throws IllegalArgumentException 顶点数为负时抛出
     */
    public AdjacencyMatrixGraph(int vertexCount) {
        if (vertexCount < 0) {
            throw new IllegalArgumentException("顶点数不能为负: " + vertexCount);
        }
        this.matrix = new int[vertexCount][vertexCount];
    }

    @Override
    public int vertexCount() {
        return matrix.length;
    }

    @Override
    public int edgeCount() {
        return edgeCount;
    }

    @Override
    public List<Edge> neighbors(int vertex) {
        checkVertex(vertex);
        List<Edge> result = new ArrayList<>();
        for (int to = 0; to < matrix.length; to++) {
            if (matrix[vertex][to] != NO_EDGE) {
                result.add(new Edge(to, matrix[vertex][to]));
            }
        }
        return Collections.unmodifiableList(result);
    }

    /**
     * 加一条无向边，权重为 1。
     *
     * @param a 顶点 a
     * @param b 顶点 b
     */
    public void addUndirectedEdge(int a, int b) {
        addUndirectedEdge(a, b, 1);
    }

    /**
     * 加一条无向边，矩阵写对称两格。
     *
     * @param a      顶点 a
     * @param b      顶点 b
     * @param weight 权重，必须为正数
     * @throws IllegalArgumentException 权重非正时抛出
     */
    public void addUndirectedEdge(int a, int b, int weight) {
        checkVertex(a);
        checkVertex(b);
        checkWeight(weight);
        matrix[a][b] = weight;
        matrix[b][a] = weight;
        edgeCount++;
    }

    /**
     * 加一条有向边，权重为 1。
     *
     * @param from 起点
     * @param to   终点
     */
    public void addDirectedEdge(int from, int to) {
        addDirectedEdge(from, to, 1);
    }

    /**
     * 加一条有向边，只写一格。
     *
     * @param from   起点
     * @param to     终点
     * @param weight 权重，必须为正数
     * @throws IllegalArgumentException 权重非正时抛出
     */
    public void addDirectedEdge(int from, int to, int weight) {
        checkVertex(from);
        checkVertex(to);
        checkWeight(weight);
        matrix[from][to] = weight;
        edgeCount++;
    }

    /**
     * 判断两个顶点之间是否有边，O(1)。
     *
     * @param from 起点
     * @param to   终点
     * @return 存在边返回 {@code true}
     */
    public boolean hasEdge(int from, int to) {
        checkVertex(from);
        checkVertex(to);
        return matrix[from][to] != NO_EDGE;
    }

    /**
     * 取边权。
     *
     * @param from 起点
     * @param to   终点
     * @return 边权；无边返回 0
     */
    public int weight(int from, int to) {
        checkVertex(from);
        checkVertex(to);
        return matrix[from][to];
    }

    /**
     * 导出矩阵副本，避免外部改动内部状态。
     *
     * @return V×V 的权重矩阵副本
     */
    public int[][] toMatrix() {
        int[][] copy = new int[matrix.length][];
        for (int i = 0; i < matrix.length; i++) {
            copy[i] = matrix[i].clone();
        }
        return copy;
    }

    private void checkVertex(int vertex) {
        if (!hasVertex(vertex)) {
            throw new IndexOutOfBoundsException("顶点越界: " + vertex + ", 顶点数=" + matrix.length);
        }
    }

    private void checkWeight(int weight) {
        if (weight <= 0) {
            throw new IllegalArgumentException("权重必须为正数（0 被用作「无边」的标记）: " + weight);
        }
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder("AdjacencyMatrixGraph{")
                .append(matrix.length).append(" 个顶点, ").append(edgeCount).append(" 条边}\n");
        for (int[] row : matrix) {
            builder.append("  ").append(java.util.Arrays.toString(row)).append('\n');
        }
        return builder.toString();
    }
}
