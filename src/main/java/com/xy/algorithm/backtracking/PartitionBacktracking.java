package com.xy.algorithm.backtracking;

import java.util.ArrayList;
import java.util.List;

/**
 * 切割型回溯：把字符串切成若干段，对每一段单独判断是否合法。
 *
 * <p>与子集/组合的区别在于：切割的「候选」是<b>切点位置</b>而不是元素下标。
 * 循环变量 {@code end} 表示「当前这一段切到哪」，递归时从 {@code end + 1} 继续切下一段。
 *
 * <p>两个经典问题：
 * <ul>
 *   <li><b>回文分割</b>：每段必须是回文，切完整个字符串就得到一个方案。</li>
 *   <li><b>复原 IP 地址</b>：必须切 4 段，每段是 0~255 且不含前导零。</li>
 * </ul>
 *
 * <p>两处剪枝很关键：段数已满就停止、段值超限就 {@code break}（因为再往后只会更大或更长）。
 */
public final class PartitionBacktracking {

    private PartitionBacktracking() {
    }

    /**
     * 回文分割：把字符串切成若干段，每段都是回文。
     *
     * @param s 字符串
     * @return 所有分割方案；空字符串返回只含一个空方案的列表
     */
    public static List<List<String>> partition(String s) {
        List<List<String>> result = new ArrayList<>();
        cutPalindrome(s, 0, new ArrayList<>(), result);
        return result;
    }

    /**
     * 复原 IP 地址：插入三个点，得到所有合法 IP。
     *
     * @param s 只含数字的字符串
     * @return 所有合法 IP；无法复原时返回空列表
     * @throws IllegalArgumentException 含非数字字符时抛出
     */
    public static List<String> restoreIpAddresses(String s) {
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c < '0' || c > '9') {
                throw new IllegalArgumentException("IP 字符串只能包含数字，遇到: " + c);
            }
        }
        List<String> result = new ArrayList<>();
        buildIp(s, 0, new ArrayList<>(), result);
        return result;
    }

    private static void cutPalindrome(String s, int start, List<String> path, List<List<String>> result) {
        if (start == s.length()) {
            result.add(new ArrayList<>(path));
            return;
        }
        for (int end = start; end < s.length(); end++) {
            if (!isPalindrome(s, start, end)) {
                continue;
            }
            path.add(s.substring(start, end + 1));
            cutPalindrome(s, end + 1, path, result);
            path.remove(path.size() - 1);
        }
    }

    private static void buildIp(String s, int start, List<String> segments, List<String> result) {
        if (segments.size() == 4) {
            if (start == s.length()) {
                result.add(String.join(".", segments));
            }
            return;
        }
        for (int end = start; end < s.length() && end - start < 3; end++) {
            String part = s.substring(start, end + 1);
            if (part.length() > 1 && part.charAt(0) == '0') {
                break;
            }
            if (Integer.parseInt(part) > 255) {
                break;
            }
            segments.add(part);
            buildIp(s, end + 1, segments, result);
            segments.remove(segments.size() - 1);
        }
    }

    private static boolean isPalindrome(String s, int start, int end) {
        while (start < end) {
            if (s.charAt(start) != s.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
}
