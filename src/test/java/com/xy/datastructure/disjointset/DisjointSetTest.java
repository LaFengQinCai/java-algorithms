package com.xy.datastructure.disjointset;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * {@link DisjointSet} 的单元测试。
 */
@DisplayName("DisjointSet 并查集")
class DisjointSetTest {

    @Test
    @DisplayName("初始时每个元素自成一组")
    void shouldStartWithSingletonSets() {
        DisjointSet set = new DisjointSet(5);
        assertEquals(5, set.size());
        assertEquals(5, set.componentCount());
        for (int i = 0; i < 5; i++) {
            assertEquals(i, set.find(i));
        }
        assertFalse(set.connected(0, 1));
    }

    @Test
    @DisplayName("元素个数为负抛 IllegalArgumentException")
    void shouldRejectNegativeSize() {
        assertThrows(IllegalArgumentException.class, () -> new DisjointSet(-1));
    }

    @Test
    @DisplayName("下标越界抛 IndexOutOfBoundsException")
    void shouldRejectIllegalIndex() {
        DisjointSet set = new DisjointSet(3);
        assertThrows(IndexOutOfBoundsException.class, () -> set.find(3));
        assertThrows(IndexOutOfBoundsException.class, () -> set.find(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> set.union(0, 3));
    }

    @Test
    @DisplayName("合并后同组，集合数减一")
    void shouldUnionTwoSets() {
        DisjointSet set = new DisjointSet(5);
        assertTrue(set.union(0, 1));
        assertTrue(set.connected(0, 1));
        assertEquals(4, set.componentCount());
        assertEquals(set.find(0), set.find(1));
    }

    @Test
    @DisplayName("重复合并返回 false，集合数不变")
    void shouldIgnoreRedundantUnion() {
        DisjointSet set = new DisjointSet(3);
        assertTrue(set.union(0, 1));
        assertFalse(set.union(0, 1));
        assertFalse(set.union(1, 0));
        assertEquals(2, set.componentCount());
    }

    @Test
    @DisplayName("传递性：a-b、b-c 合并后 a 与 c 也连通")
    void shouldBeTransitive() {
        DisjointSet set = new DisjointSet(4);
        set.union(0, 1);
        set.union(1, 2);
        assertTrue(set.connected(0, 2));
        assertEquals(2, set.componentCount());
        assertFalse(set.connected(0, 3));
    }

    @Test
    @DisplayName("路径压缩：链式合并后，沿途节点都直接指向根")
    void shouldCompressPaths() {
        DisjointSet set = new DisjointSet(6);
        for (int i = 0; i < 5; i++) {
            set.union(i, i + 1);
        }
        int root = set.find(0);
        for (int i = 0; i < 6; i++) {
            assertEquals(root, set.find(i));
            assertEquals(root, set.parentOf(i), "压缩后 parent 应该直接指向根");
        }
        assertEquals(1, set.componentCount());
    }

    @Test
    @DisplayName("全部合并后只剩一个集合")
    void shouldCollapseToOneComponent() {
        DisjointSet set = new DisjointSet(100);
        for (int i = 1; i < 100; i++) {
            assertTrue(set.union(0, i));
        }
        assertEquals(1, set.componentCount());
        assertTrue(set.connected(0, 99));
        assertTrue(set.connected(37, 88));
    }

    @Test
    @DisplayName("用并查集找出多余的连接（等价于判断加入这条边是否会成环）")
    void shouldDetectRedundantConnection() {
        // 边集：1-2, 2-3, 3-4, 1-4, 1-5，其中 1-4 加入时会成环
        int[][] edges = {{1, 2}, {2, 3}, {3, 4}, {1, 4}, {1, 5}};
        DisjointSet set = new DisjointSet(6);

        int[] redundant = null;
        for (int[] edge : edges) {
            if (!set.union(edge[0], edge[1])) {
                redundant = edge;
                break;
            }
        }
        assertEquals(4, redundant[1]);
        assertEquals(1, redundant[0]);
        assertEquals(3, set.componentCount(),
                "命中 1-4 时提前退出，此时分组为 {0}、{1,2,3,4}、{5}");
    }

    @Test
    @DisplayName("空集合法：n = 0 时没有元素")
    void shouldAllowEmptySet() {
        DisjointSet set = new DisjointSet(0);
        assertEquals(0, set.size());
        assertEquals(0, set.componentCount());
        assertThrows(IndexOutOfBoundsException.class, () -> set.find(0));
    }
}
