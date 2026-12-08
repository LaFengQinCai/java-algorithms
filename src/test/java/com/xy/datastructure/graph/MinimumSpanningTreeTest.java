package com.xy.datastructure.graph;

import com.xy.datastructure.disjointset.DisjointSet;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * {@link MinimumSpanningTree} 的单元测试。
 *
 * <p>基准图（6 个顶点）：边集 {(0,1,4), (0,2,2), (1,2,1), (1,3,5), (2,3,8),
 * (2,4,10), (3,4,2), (3,5,6), (4,5,3)}，最小生成树总权值 13。
 */
@DisplayName("MinimumSpanningTree 最小生成树")
class MinimumSpanningTreeTest {

    private static final List<MinimumSpanningTree.MstEdge> EDGES = List.of(
            new MinimumSpanningTree.MstEdge(0, 1, 4),
            new MinimumSpanningTree.MstEdge(0, 2, 2),
            new MinimumSpanningTree.MstEdge(1, 2, 1),
            new MinimumSpanningTree.MstEdge(1, 3, 5),
            new MinimumSpanningTree.MstEdge(2, 3, 8),
            new MinimumSpanningTree.MstEdge(2, 4, 10),
            new MinimumSpanningTree.MstEdge(3, 4, 2),
            new MinimumSpanningTree.MstEdge(3, 5, 6),
            new MinimumSpanningTree.MstEdge(4, 5, 3));

    private static AdjacencyListGraph sampleGraph() {
        AdjacencyListGraph graph = new AdjacencyListGraph(6);
        for (MinimumSpanningTree.MstEdge edge : EDGES) {
            graph.addUndirectedEdge(edge.from(), edge.to(), edge.weight());
        }
        return graph;
    }

    @Test
    @DisplayName("Kruskal 选出 V-1 条边，总权值 13")
    void shouldRunKruskal() {
        List<MinimumSpanningTree.MstEdge> mst = MinimumSpanningTree.kruskal(6, EDGES);
        assertEquals(5, mst.size());
        assertEquals(13, MinimumSpanningTree.totalWeight(mst));
        assertSpanning(mst, 6);
    }

    @Test
    @DisplayName("Prim 得到与 Kruskal 相同的总权值")
    void shouldRunPrim() {
        List<MinimumSpanningTree.MstEdge> mst = MinimumSpanningTree.prim(sampleGraph());
        assertEquals(5, mst.size());
        assertEquals(13, MinimumSpanningTree.totalWeight(mst));
        assertSpanning(mst, 6);
    }

    @Test
    @DisplayName("两种算法的总权值必须一致（MST 权值唯一）")
    void shouldAgreeBetweenAlgorithms() {
        assertEquals(MinimumSpanningTree.totalWeight(MinimumSpanningTree.kruskal(6, EDGES)),
                MinimumSpanningTree.totalWeight(MinimumSpanningTree.prim(sampleGraph())));
    }

    @Test
    @DisplayName("图不连通时返回最小生成森林")
    void shouldReturnForestWhenDisconnected() {
        List<MinimumSpanningTree.MstEdge> edges = List.of(
                new MinimumSpanningTree.MstEdge(0, 1, 1),
                new MinimumSpanningTree.MstEdge(2, 3, 2));
        AdjacencyListGraph graph = new AdjacencyListGraph(4);
        graph.addUndirectedEdge(0, 1, 1);
        graph.addUndirectedEdge(2, 3, 2);

        assertEquals(2, MinimumSpanningTree.kruskal(4, edges).size());
        assertEquals(2, MinimumSpanningTree.prim(graph).size());
        assertEquals(3, MinimumSpanningTree.totalWeight(MinimumSpanningTree.kruskal(4, edges)));
    }

    @Test
    @DisplayName("单个顶点：生成树为空")
    void shouldHandleSingleVertex() {
        assertEquals(0, MinimumSpanningTree.kruskal(1, List.of()).size());
        assertEquals(0, MinimumSpanningTree.prim(new AdjacencyListGraph(1)).size());
    }

    @Test
    @DisplayName("零个顶点：直接返回空")
    void shouldHandleNoVertex() {
        assertTrue(MinimumSpanningTree.prim(new AdjacencyListGraph(0)).isEmpty());
        assertTrue(MinimumSpanningTree.kruskal(0, List.of()).isEmpty());
    }

    @Test
    @DisplayName("平坦图：所有边权重相同时任选 V-1 条")
    void shouldHandleEqualWeights() {
        List<MinimumSpanningTree.MstEdge> edges = List.of(
                new MinimumSpanningTree.MstEdge(0, 1, 1),
                new MinimumSpanningTree.MstEdge(1, 2, 1),
                new MinimumSpanningTree.MstEdge(2, 0, 1));
        List<MinimumSpanningTree.MstEdge> mst = MinimumSpanningTree.kruskal(3, edges);
        assertEquals(2, mst.size());
        assertEquals(2, MinimumSpanningTree.totalWeight(mst));
        assertSpanning(mst, 3);
    }

    /** 校验选出的边确实构成生成树：数量为 V-1 且把所有顶点连成一片。 */
    private static void assertSpanning(List<MinimumSpanningTree.MstEdge> mst, int vertexCount) {
        assertEquals(vertexCount - 1, mst.size(), "生成树边数应为 V-1");
        DisjointSet set = new DisjointSet(vertexCount);
        for (MinimumSpanningTree.MstEdge edge : mst) {
            assertTrue(set.union(edge.from(), edge.to()), "选中的边不能构成环");
        }
        assertEquals(1, set.componentCount(), "所有顶点应连成一片");
    }
}
