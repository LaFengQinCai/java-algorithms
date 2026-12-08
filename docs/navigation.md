# 知识点导航

数据结构与算法的知识点总目录，用来掌握进度、快速跳转到实现。

- 实现位置：`com.xy.datastructure` / `com.xy.algorithm`，测试在同名包下
- 状态标记：✅ 已完成（有实现 + JUnit 测试）、⬜ 待实现
- 刷题进度另见 [`roadmap.md`](roadmap.md)

**怎么用**

1. 从上往下按顺序过，一次只攻一个知识点，不要跳着来
2. 每个知识点的验收标准：能不看笔记写出核心操作、能说清时间与空间复杂度、能举出使用场景
3. 做完把状态改成 ✅，并把过程中踩的坑补到对应类的 Javadoc

---

## 一、数据结构

### 1.1 线性结构 · `com.xy.datastructure.linear`

| 状态 | 知识点 | 实现类 | 核心要点 |
| :--: | --- | --- | --- |
| ✅ | 动态数组 | [`IntArrayList`](../src/main/java/com/xy/datastructure/linear/IntArrayList.java) | 1.5 倍扩容；尾部追加均摊 O(1)；中间插入 O(n) 要搬移 |
| ✅ | 单向链表 | [`SinglyLinkedList`](../src/main/java/com/xy/datastructure/linear/SinglyLinkedList.java) | 哨兵节点统一头/中操作；尾指针让 addLast 变 O(1)，removeLast 仍 O(n) |
| ✅ | 双向链表 | [`DoublyLinkedList`](../src/main/java/com/xy/datastructure/linear/DoublyLinkedList.java) | 头尾都能 O(1) 增删；代价是每个节点多存一个引用 |
| ✅ | 栈 | [`ArrayStack`](../src/main/java/com/xy/datastructure/linear/ArrayStack.java) | LIFO；数组实现，push/pop 均摊 O(1) |
| ✅ | 队列 | [`LinkedQueue`](../src/main/java/com/xy/datastructure/linear/LinkedQueue.java) | FIFO；头删尾插，两个指针操作都是 O(1) |
| ✅ | 双端队列 | [`ArrayDequeImpl`](../src/main/java/com/xy/datastructure/linear/ArrayDequeImpl.java) | 环形数组，两端 O(1) 进出；下标回绕必须用 `Math.floorMod` |

### 1.2 哈希表 · `com.xy.datastructure.hash`

| 状态 | 知识点 | 实现类 | 核心要点 |
| :--: | --- | --- | --- |
| ✅ | 链地址法 | [`ChainedHashMap`](../src/main/java/com/xy/datastructure/hash/ChainedHashMap.java) | 冲突挂链；2 的幂容量 + 哈希扰动；负载因子 0.75 触发翻倍扩容 |
| ✅ | 开放寻址法 | [`OpenAddressingHashMap`](../src/main/java/com/xy/datastructure/hash/OpenAddressingHashMap.java) | 线性探测；删除必须留墓碑，插入优先复用墓碑 |
| ✅ | LRU 缓存 | [`LruCache`](../src/main/java/com/xy/datastructure/hash/LruCache.java) | HashMap + 双链表，读写与淘汰都 O(1) |

### 1.3 堆与优先队列 · `com.xy.datastructure.heap`

| 状态 | 知识点 | 实现类 | 核心要点 |
| :--: | --- | --- | --- |
| ✅ | 二叉堆 | [`BinaryHeap`](../src/main/java/com/xy/datastructure/heap/BinaryHeap.java) | 数组存储，下标 2i+1/2i+2；上浮下沉；建堆 O(n)、增删 O(log n) |
| ✅ | 优先队列 | [`PriorityQueueByHeap`](../src/main/java/com/xy/datastructure/heap/PriorityQueueByHeap.java) | 堆 + 队列语义；默认最小值优先，`poll` 有序、遍历无序 |

### 1.4 树 · `com.xy.datastructure.tree`

| 状态 | 知识点 | 实现类 | 核心要点 |
| :--: | --- | --- | --- |
| ✅ | 二叉树遍历 | [`BinaryTreeTraversal`](../src/main/java/com/xy/datastructure/tree/BinaryTreeTraversal.java) | 前/中/后序的递归与迭代写法；层序即 BFS；后序可「根右左」后反转 |
| ✅ | 二叉搜索树 | [`BinarySearchTree`](../src/main/java/com/xy/datastructure/tree/BinarySearchTree.java) | 中序有序；删除分叶子/单孩子/双孩子；升序插入会退化成链 O(n) |
| ✅ | AVL 树 | [`AvlTree`](../src/main/java/com/xy/datastructure/tree/AvlTree.java) | 四种旋转（LL/RR/LR/RL）；缓存高度；插入删除后回溯调整 |
| ✅ | 前缀树 | [`Trie`](../src/main/java/com/xy/datastructure/tree/Trie.java) | 26 叉数组；插入/查找/前缀匹配都 O(L)；空间换时间 |

### 1.5 图 · `com.xy.datastructure.graph`

| 状态 | 知识点 | 实现类 | 核心要点 |
| :--: | --- | --- | --- |
| ✅ | 邻接表 | [`AdjacencyListGraph`](../src/main/java/com/xy/datastructure/graph/AdjacencyListGraph.java) | 稀疏图首选；遍历邻居 O(顶点度数)；判边 O(度数) |
| ✅ | 邻接矩阵 | [`AdjacencyMatrixGraph`](../src/main/java/com/xy/datastructure/graph/AdjacencyMatrixGraph.java) | 稠密图或需 O(1) 判边；空间 O(V²)；0 表示无边 |
| ✅ | 图的遍历 | [`GraphTraversal`](../src/main/java/com/xy/datastructure/graph/GraphTraversal.java) | BFS 逐层（无权最短路）；DFS 求连通分量 |
| ✅ | 拓扑排序 | [`TopologicalSort`](../src/main/java/com/xy/datastructure/graph/TopologicalSort.java) | Kahn 入度法 + DFS 三色标记；顺便判环 |
| ✅ | 最短路 | [`ShortestPath`](../src/main/java/com/xy/datastructure/graph/ShortestPath.java) | Dijkstra（非负权）、Bellman-Ford（负权 + 负环）、Floyd（全源） |
| ✅ | 最小生成树 | [`MinimumSpanningTree`](../src/main/java/com/xy/datastructure/graph/MinimumSpanningTree.java) | Kruskal（排序 + 并查集）、Prim（堆优化）；不连通返回森林 |

### 1.6 并查集 · `com.xy.datastructure.disjointset`

| 状态 | 知识点 | 实现类 | 核心要点 |
| :--: | --- | --- | --- |
| ✅ | 并查集 | [`DisjointSet`](../src/main/java/com/xy/datastructure/disjointset/DisjointSet.java) | 路径压缩 + 按秩合并，均摊 O(α(n))；判连通、判环、Kruskal |

---

## 二、算法

### 2.1 排序 · `com.xy.algorithm.sort`

| 状态 | 知识点 | 实现类 | 核心要点 |
| :--: | --- | --- | --- |
| ✅ | 冒泡 / 选择 / 插入 | [`BasicSorts`](../src/main/java/com/xy/algorithm/sort/BasicSorts.java) | O(n²)；插入排序对近乎有序数据最快，是工业排序的小规模兜底 |
| ✅ | 希尔排序 | [`ShellSort`](../src/main/java/com/xy/algorithm/sort/ShellSort.java) | 插入排序的增量版本，先大步长再缩小，突破 O(n²) |
| ✅ | 归并排序 | [`MergeSort`](../src/main/java/com/xy/algorithm/sort/MergeSort.java) | 稳定 O(n log n)，额外空间 O(n)；递归与迭代两版 |
| ✅ | 快速排序 | [`QuickSort`](../src/main/java/com/xy/algorithm/sort/QuickSort.java) | 平均 O(n log n)、最差 O(n²)；随机基准 + 小数组切插入 |
| ✅ | 堆排序 | [`HeapSort`](../src/main/java/com/xy/algorithm/sort/HeapSort.java) | 原地且最坏 O(n log n)，代价是缓存不友好 |
| ✅ | 计数 / 基数排序 | [`CountingSort`](../src/main/java/com/xy/algorithm/sort/CountingSort.java) · [`RadixSort`](../src/main/java/com/xy/algorithm/sort/RadixSort.java) | 非比较排序；计数受限值域，基数按字节 4 轮 + 符号位翻转 |
| ✅ | 排序总览 | [`SortingAlgorithm`](../src/main/java/com/xy/algorithm/sort/SortingAlgorithm.java) | 九种算法的最佳/平均/最坏、空间、稳定性集中成枚举 |

### 2.2 查找 · `com.xy.algorithm.search`

| 状态 | 知识点 | 实现类 | 核心要点 |
| :--: | --- | --- | --- |
| ✅ | 二分三种模板 | [`BinarySearch`](../src/main/java/com/xy/algorithm/search/BinarySearch.java) | 找值（闭区间）与上下界（半开区间）；`mid` 用 `left + ((right-left)>>>1)` 防溢出 |
| ✅ | 二分变形 | [`BinarySearchVariants`](../src/main/java/com/xy/algorithm/search/BinarySearchVariants.java) | 旋转数组找值/找最小、峰值、插入位置、答案二分（整数平方根） |

### 2.3 动态规划 · `com.xy.algorithm.dynamicprogramming`

| 状态 | 知识点 | 实现类 | 核心要点 |
| :--: | --- | --- | --- |
| ✅ | 线性 DP | [`LinearDp`](../src/main/java/com/xy/algorithm/dynamicprogramming/LinearDp.java) | 爬楼梯、打家劫舍、最大子数组和、LIS、股票；状态定义是第一步 |
| ✅ | 背包问题 | [`Knapsack`](../src/main/java/com/xy/algorithm/dynamicprogramming/Knapsack.java) | 0-1 背包倒序、完全背包正序；分割等和子集是 0-1 的变形 |
| ✅ | 区间 DP | [`IntervalDp`](../src/main/java/com/xy/algorithm/dynamicprogramming/IntervalDp.java) | 按区间长度枚举；回文类比两端，合并类枚举分割点 |
| ✅ | 树形 DP | [`TreeDp`](../src/main/java/com/xy/algorithm/dynamicprogramming/TreeDp.java) | 后序遍历汇总子树；最大路径和、树上打家劫舍、直径 |

### 2.4 贪心 · `com.xy.algorithm.greedy`

| 状态 | 知识点 | 实现类 | 核心要点 |
| :--: | --- | --- | --- |
| ✅ | 区间调度 | [`IntervalScheduling`](../src/main/java/com/xy/algorithm/greedy/IntervalScheduling.java) | 按右端点排序后选不相交区间；正确性靠交换论证 |
| ✅ | 跳跃 / 覆盖 | [`JumpGameModels`](../src/main/java/com/xy/algorithm/greedy/JumpGameModels.java) | 维护最远可达范围；最少跳数相当于用 O(1) 空间做 BFS 分层 |
| ✅ | 分配与排序贪心 | [`GreedyPatterns`](../src/main/java/com/xy/algorithm/greedy/GreedyPatterns.java) | 饼干分配、划分字母区间、分发糖果（双向贪心） |

### 2.5 回溯 · `com.xy.algorithm.backtracking`

| 状态 | 知识点 | 实现类 | 核心要点 |
| :--: | --- | --- | --- |
| ✅ | 排列 / 组合 / 子集 | [`BacktrackingBasics`](../src/main/java/com/xy/algorithm/backtracking/BacktrackingBasics.java) | 「选或不选」决策树；去重要先排序再跳过同层重复值 |
| ✅ | 网格与棋盘 | [`GridBacktracking`](../src/main/java/com/xy/algorithm/backtracking/GridBacktracking.java) | N 皇后（三个布尔数组做约束传播）、单词搜索（原地标记与撤销） |
| ✅ | 切割问题 | [`PartitionBacktracking`](../src/main/java/com/xy/algorithm/backtracking/PartitionBacktracking.java) | 回文分割、复原 IP；在切点处递归并剪枝 |

---

## 三、选学（面试外但值得懂）

| 知识点 | 说明 |
| --- | --- |
| KMP / 字符串匹配 | O(n) 匹配，next 数组的构造是核心 |
| 线段树 / 树状数组 | 区间查询与单点/区间更新，O(log n) |
| 状态压缩 DP | 用二进制整数表示集合状态 |
| 跳表 | 有序链表 + 多层索引，Redis 的有序集合实现 |

---

## 四、知识点与刷题专题的对应

| 知识点 | 对应 Hot 100 专题 |
| --- | --- |
| 哈希表 | `com.xy.leetcode.hashtable` |
| 动态数组 / 双指针 | `com.xy.leetcode.twopointers` |
| 滑动窗口 | `com.xy.leetcode.slidingwindow`、`substring` |
| 链表 | `com.xy.leetcode.linkedlist` |
| 二叉树、BST | `com.xy.leetcode.binarytree` |
| 堆、优先队列 | `com.xy.leetcode.heap` |
| 图、拓扑排序、Trie | `com.xy.leetcode.graph` |
| 二分查找 | `com.xy.leetcode.binarysearch` |
| 栈、单调栈 | `com.xy.leetcode.stack` |
| 动态规划 | `com.xy.leetcode.dynamicprogramming` |
| 贪心 | `com.xy.leetcode.greedy` |
| 回溯 | `com.xy.leetcode.backtracking` |

---

## 五、自检清单

每个知识点收尾时逐条确认，全过才算掌握：

- [ ] 能不看笔记写出该结构的核心操作与边界处理
- [ ] 能说出每个操作的时间复杂度，并解释为什么（比如「均摊」是怎么来的）
- [ ] 能说出它的典型使用场景，以及什么时候**不该**用
- [ ] 能说出 JDK 里对应的类是什么、为什么 JDK 那样设计
- [ ] 相关题能独立 AC，不需要提示
