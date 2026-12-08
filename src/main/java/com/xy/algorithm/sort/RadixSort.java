package com.xy.algorithm.sort;

/**
 * 基数排序（LSD，从低位到高位）。
 *
 * <p>思路：把整数看成若干位的组合，先按最低位稳定排序，再按次低位稳定排序……
 * 每一轮都是「稳定」的，所以高位排完之后，低位形成的相对顺序不会被破坏，最终整体有序。
 *
 * <p><b>为什么必须稳定</b>：这正是它依赖 {@link CountingSort} 那类稳定子排序的原因。
 * 若某一轮排序不稳定，上一轮刚建立的低位顺序就被打乱了，最终结果必然错。
 *
 * <p>本实现两个细节：
 * <ul>
 *   <li><b>按字节分桶</b>（256 进制），32 位整数只需 4 轮，比按十进制位分桶少很多。</li>
 *   <li><b>符号位翻转</b>：把 {@code value ^ 0x80000000} 当作排序键，
 *       这样有符号整数的顺序就变成了无符号顺序，负数不必单独处理。</li>
 * </ul>
 *
 * <p>复杂度 O(d·(n+b))（d 为轮数 4，b 为桶数 256），额外空间 O(n + b)。稳定。
 */
public final class RadixSort {

    private static final int BITS_PER_PASS = 8;

    private static final int BUCKET_COUNT = 1 << BITS_PER_PASS;

    private static final int SIGN_BIT_FLIP = 0x8000_0000;

    private RadixSort() {
    }

    /**
     * 基数排序，支持负数与 {@code Integer.MIN_VALUE}。
     *
     * @param data 待排序数组，原地修改
     */
    public static void sort(int[] data) {
        int length = data.length;
        if (length < 2) {
            return;
        }
        int[] buffer = new int[length];
        for (int shift = 0; shift < Integer.SIZE; shift += BITS_PER_PASS) {
            int[] count = new int[BUCKET_COUNT + 1];
            for (int value : data) {
                count[digit(value, shift) + 1]++;
            }
            for (int i = 1; i <= BUCKET_COUNT; i++) {
                count[i] += count[i - 1];
            }
            for (int value : data) {
                buffer[count[digit(value, shift)]++] = value;
            }
            System.arraycopy(buffer, 0, data, 0, length);
        }
    }

    /** 取出降序无关的「位桶号」：先翻转符号位，再右移截取一个字节。 */
    private static int digit(int value, int shift) {
        return ((value ^ SIGN_BIT_FLIP) >>> shift) & (BUCKET_COUNT - 1);
    }
}
