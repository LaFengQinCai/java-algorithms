package com.xy.algorithm.sort;

/**
 * 排序算法对照表。
 *
 * <p>把这九种排序的复杂度、空间、稳定性集中成一份可查询的数据，
 * 既是一张速查表，也能在代码里直接引用（比如根据数据规模挑选算法）。
 *
 * <p>几个必须记住的结论：
 * <ul>
 *   <li>比较排序的<b>下界</b>是 Ω(n log n)，任何基于比较的算法都快不过它。</li>
 *   <li>计数/基数排序能到线性，是因为它们<b>不比较</b>，靠的是值域或位的分布信息。</li>
 *   <li><b>稳定</b>的只有：冒泡、插入、归并、计数、基数。快排和堆排不稳定，选择排序也不稳定。</li>
 *   <li>原地且最坏 O(n log n) 的只有堆排序；平均最快的是快速排序。</li>
 * </ul>
 *
 * <p>工程上不必自己挑：{@code Arrays.sort} 对基本类型用双轴快排，对对象用 TimSort（归并的改进），
 * 它们已经按数据规模、有序程度做了自适应。
 */
public enum SortingAlgorithm {

    /** 冒泡排序。 */
    BUBBLE("冒泡排序", "O(n)", "O(n²)", "O(n²)", "O(1)", true,
            "带 swapped 早退，近乎有序时接近 O(n)；教学用"),

    /** 选择排序。 */
    SELECTION("选择排序", "O(n²)", "O(n²)", "O(n²)", "O(1)", false,
            "交换次数最少（最多 n-1 次），适合交换成本高的场景"),

    /** 插入排序。 */
    INSERTION("插入排序", "O(n)", "O(n²)", "O(n²)", "O(1)", true,
            "小数组与近乎有序数据最优，是工业排序的小规模兜底"),

    /** 希尔排序。 */
    SHELL("希尔排序", "O(n log n)", "O(n^1.3)", "O(n²)", "O(1)", false,
            "插入排序的增量版；复杂度取决于增量序列"),

    /** 归并排序。 */
    MERGE("归并排序", "O(n log n)", "O(n log n)", "O(n log n)", "O(n)", true,
            "稳定且最坏也稳定；链表排序与外部排序的首选"),

    /** 快速排序。 */
    QUICK("快速排序", "O(n log n)", "O(n log n)", "O(n²)", "O(log n)", false,
            "实测最快；随机基准 + 小数组切插入可避免最坏退化"),

    /** 堆排序。 */
    HEAP("堆排序", "O(n log n)", "O(n log n)", "O(n log n)", "O(1)", false,
            "原地且最坏 O(n log n)；缓存不友好，常数因子大"),

    /** 计数排序。 */
    COUNTING("计数排序", "O(n+k)", "O(n+k)", "O(n+k)", "O(k)", true,
            "非比较排序；要求整数且值域 O(n) 量级"),

    /** 基数排序。 */
    RADIX("基数排序", "O(d(n+b))", "O(d(n+b))", "O(d(n+b))", "O(n+b)", true,
            "非比较排序；按位多轮稳定排序，d 为轮数、b 为桶数");

    private final String displayName;

    private final String bestCase;

    private final String averageCase;

    private final String worstCase;

    private final String space;

    private final boolean stable;

    private final String note;

    SortingAlgorithm(String displayName, String bestCase, String averageCase, String worstCase,
                     String space, boolean stable, String note) {
        this.displayName = displayName;
        this.bestCase = bestCase;
        this.averageCase = averageCase;
        this.worstCase = worstCase;
        this.space = space;
        this.stable = stable;
        this.note = note;
    }

    /**
     * 中文名称。
     *
     * @return 显示名
     */
    public String displayName() {
        return displayName;
    }

    /**
     * 最好情况复杂度。
     *
     * @return 复杂度描述
     */
    public String bestCase() {
        return bestCase;
    }

    /**
     * 平均情况复杂度。
     *
     * @return 复杂度描述
     */
    public String averageCase() {
        return averageCase;
    }

    /**
     * 最坏情况复杂度。
     *
     * @return 复杂度描述
     */
    public String worstCase() {
        return worstCase;
    }

    /**
     * 额外空间。
     *
     * @return 空间描述
     */
    public String space() {
        return space;
    }

    /**
     * 是否稳定。
     *
     * @return 稳定返回 {@code true}
     */
    public boolean stable() {
        return stable;
    }

    /**
     * 使用要点。
     *
     * @return 一句话说明
     */
    public String note() {
        return note;
    }
}
