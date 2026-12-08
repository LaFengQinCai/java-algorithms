package com.xy.datastructure.graph;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 邻接表图。
 *
 * <p>存储结构：{@code List<List<Edge>>}，每个顶点对应一个列表，装它所有的出边。
 * 空间 O(V + E)，遍历某个顶点的邻居只花 O(它的度数)，所以<b>稀疏图首选</b>。
 *
 * <p>与 {@link AdjacencyMatrixGraph} 的取舍：
 * <ul>
 *   <li>邻接表：省空间、遍历邻居快；判断「a 到 b 有没有边」需要扫 a 的邻居，O(度数)。</li>
 *   <li>邻接矩阵：空间 O(V²)、判边 O(1)；遍历邻居要扫一整行，O(V)。</li>
 * </ul>
 *
 * <p>本实现允许同一对顶点间存在多条边（多重图），也允许自环。
 */
public class AdjacencyListGraph implements Graph {

    private final int vertexCount;

    private final List<List<Edge>> adjacency;

    /** 边数：无向图的一条边只算一次。 */
    private int edgeCount;

    /**
     * 创建只有顶点、没有边的图。
     *
     * @param vertexCount 顶点数
     * @throws IllegalArgumentException 顶点数为负时抛出
     */
    public AdjacencyListGraph(int vertexCount) {
        if (vertexCount < 0) {
            throw new IllegalArgumentException("顶点数不能为负: " + vertexCount);
        }
        this.vertexCount = vertexCount;
        this.adjacency = new ArrayList<>(vertexCount);
        for (int i = 0; i < vertexCount; i++) {
            adjacency.add(new ArrayList<>());
        }
    }

    @Override
    public int vertexCount() {
        return vertexCount;
    }

    @Override
    public int edgeCount() {
        return edgeCount;
    }

    @Override
    public List<Edge> neighbors(int vertex) {
        checkVertex(vertex);
        return Collections.unmodifiableList(adjacency.get(vertex));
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
     * 加一条无向边，在两个顶点的邻接表里各挂一项。
     *
     * @param a      顶点 a
     * @param b      顶点 b
     * @param weight 权重
     * @throws IndexOutOfBoundsException 顶点下标越界时抛出
     */
    public void addUndirectedEdge(int a, int b, int weight) {
        checkVertex(a);
        checkVertex(b);
        adjacency.get(a).add(new Edge(b, weight));
        adjacency.get(b).add(new Edge(a, weight));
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
     * 加一条有向边，只在起点一侧挂一项。
     *
     * @param from   起点
     * @param to     终点
     * @param weight 权重
     * @throws IndexOutOfBoundsException 顶点下标越界时抛出
     */
    public void addDirectedEdge(int from, int to, int weight) {
        checkVertex(from);
        checkVertex(to);
        adjacency.get(from).add(new Edge(to, weight));
        edgeCount++;
    }

    /**
     * 判断两个顶点之间是否有边。
     *
     * @param from 起点
     * @param to   终点
     * @return 存在边返回 {@code true}
     */
    public boolean hasEdge(int from, int to) {
        checkVertex(from);
        checkVertex(to);
        for (Edge edge : adjacency.get(from)) {
            if (edge.to() == to) {
                return true;
            }
        }
        return false;
    }

    /**
     * 转成邻接矩阵视图，方便和另一种存储对比。
     *
     * <p>0 表示没有边；同一对顶点有多条边时取<b>权重最小</b>的那条。
     *
     * @return V×V 的权重矩阵
     */
    public int[][] toAdjacencyMatrix() {
        int[][] matrix = new int[vertexCount][vertexCount];
        for (int from = 0; from < vertexCount; from++) {
            for (Edge edge : adjacency.get(from)) {
                int current = matrix[from][edge.to()];
                if (current == 0 || edge.weight() < current) {
                    matrix[from][edge.to()] = edge.weight();
                }
            }
        }
        return matrix;
    }

    private void checkVertex(int vertex) {
        if (!hasVertex(vertex)) {
            throw new IndexOutOfBoundsException("顶点越界: " + vertex + ", 顶点数=" + vertexCount);
        }
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder("AdjacencyListGraph{").append(vertexCount)
                .append(" 个顶点, ").append(edgeCount).append(" 条边}\n");
        for (int from = 0; from < vertexCount; from++) {
            builder.append("  ").append(from).append(" -> ").append(adjacency.get(from)).append('\n');
        }
        return builder.toString();
    }
}
