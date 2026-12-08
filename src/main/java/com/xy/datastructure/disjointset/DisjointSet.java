package com.xy.datastructure.disjointset;

/**
 * 手写并查集（Union-Find / 不相交集）。
 *
 * <p>解决的问题：维护一堆元素的分组关系，支持两种操作——「把两组并起来」和「问两个元素是不是同组」，
 * 而且这两件事要接近 O(1)。典型场景：判连通分量、判环、Kruskal 最小生成树。
 *
 * <p>两个优化缺一不可：
 * <ul>
 *   <li><b>路径压缩（find）</b>：找到根之后，把沿途所有节点直接挂到根上。
 *       下次查找就是一步到位，树被压得极扁。</li>
 *   <li><b>按秩合并（union）</b>：把矮树的根挂到高树的根下面，避免合并出深链。
 *       「秩」是树高的上界，只在两棵树一样高时才递增。</li>
 * </ul>
 *
 * <p>两者配合后，单次操作的均摊复杂度是 O(α(n))，其中 α 是反阿克曼函数，
 * 在任何现实规模下都不超过 4，可以当作常数。
 *
 * <p>空间 O(n)。元素用 {@code [0, n)} 的整数下标表示，如果需要处理任意类型，
 * 额外维护一个 {@code Map<元素, 下标>} 即可。
 */
public class DisjointSet {

    /** 父节点数组，根节点满足 {@code parent[i] == i}。 */
    private final int[] parent;

    /** 秩（树高的上界），只对根节点有意义。 */
    private final int[] rank;

    /** 当前集合（连通分量）个数。 */
    private int componentCount;

    /**
     * 创建并查集，初始时有 n 个互不相交的集合。
     *
     * @param n 元素个数，取值范围 {@code [0, Integer.MAX_VALUE)}
     * @throws IllegalArgumentException n 为负时抛出
     */
    public DisjointSet(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("元素个数不能为负: " + n);
        }
        this.parent = new int[n];
        this.rank = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        this.componentCount = n;
    }

    /**
     * 元素个数。
     *
     * @return 元素总数
     */
    public int size() {
        return parent.length;
    }

    /**
     * 当前集合个数；每次成功合并减一。
     *
     * @return 集合数量
     */
    public int componentCount() {
        return componentCount;
    }

    /**
     * 查找根节点，同时做路径压缩。
     *
     * @param x 元素下标
     * @return 根节点下标
     * @throws IndexOutOfBoundsException 下标越界时抛出
     */
    public int find(int x) {
        checkIndex(x);
        int root = x;
        while (parent[root] != root) {
            root = parent[root];
        }
        // 第二遍：把沿途节点全部挂到根上
        int current = x;
        while (parent[current] != root) {
            int next = parent[current];
            parent[current] = root;
            current = next;
        }
        return root;
    }

    /**
     * 判断两个元素是否同属一个集合。
     *
     * @param a 元素下标
     * @param b 元素下标
     * @return 同集合返回 {@code true}
     */
    public boolean connected(int a, int b) {
        return find(a) == find(b);
    }

    /**
     * 合并两个元素所在的集合。
     *
     * @param a 元素下标
     * @param b 元素下标
     * @return 发生了合并且集合数减一时返回 {@code true}；本来就在同一集合返回 {@code false}
     */
    public boolean union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);
        if (rootA == rootB) {
            return false;
        }
        if (rank[rootA] < rank[rootB]) {
            parent[rootA] = rootB;
        } else if (rank[rootA] > rank[rootB]) {
            parent[rootB] = rootA;
        } else {
            parent[rootB] = rootA;
            rank[rootA]++;
        }
        componentCount--;
        return true;
    }

    /**
     * 查看某元素当前父节点，用于验证路径压缩效果。
     *
     * @param x 元素下标
     * @return 父节点下标（根本身返回自己）
     */
    public int parentOf(int x) {
        checkIndex(x);
        return parent[x];
    }

    private void checkIndex(int x) {
        if (x < 0 || x >= parent.length) {
            throw new IndexOutOfBoundsException("index=" + x + ", size=" + parent.length);
        }
    }
}
