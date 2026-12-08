package com.xy.algorithm.backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 网格与棋盘上的回溯。
 *
 * <p>两类问题的共同点是「带状态的搜索」：
 * <ul>
 *   <li><b>N 皇后</b>：逐行放置，用三个布尔数组记录「哪一列、哪条主对角线、哪条副对角线」
 *       已被占用，做到 O(1) 判断冲突。这是<bf>约束传播</bf>的思路——把校验成本从
 *       「检查整个棋盘」降到「查三个标记」。</li>
 *   <li><b>单词搜索</b>：在网格里走上一条路径匹配字符串。关键在于
 *       <b>访问标记与撤销</b>——进入格子时改成特殊值，回溯返回时改回原字符，
 *       这样同一格子不会被同一条路径重复使用，但可以被其他路径使用。</li>
 * </ul>
 *
 * <p>两个细节：
 * <ul>
 *   <li>主对角线特征值是 {@code row - col + (n - 1)}，副对角线是 {@code row + col}。</li>
 *   <li>单词搜索里改的是入参数组本身，属于「原地标记」，调用方需要注意副作用
 *       （本实现回溯结束会完全还原）。</li>
 * </ul>
 */
public final class GridBacktracking {

    private GridBacktracking() {
    }

    /**
     * N 皇后：返回所有合法摆法。
     *
     * @param n 棋盘边长
     * @return 每种摆法是一个字符串列表，{@code 'Q'} 为皇后、{@code '.'} 为空
     */
    public static List<List<String>> solveNQueens(int n) {
        List<List<String>> result = new ArrayList<>();
        if (n <= 0) {
            return result;
        }
        int[] columns = new int[n];
        boolean[] usedColumn = new boolean[n];
        boolean[] usedDiagonal = new boolean[2 * n - 1];
        boolean[] usedAntiDiagonal = new boolean[2 * n - 1];
        placeQueen(0, n, columns, usedColumn, usedDiagonal, usedAntiDiagonal, result);
        return result;
    }

    /**
     * 单词搜索：在网格中沿上下左右四个方向走，能否拼出目标单词。
     *
     * @param board 字符网格
     * @param word  目标单词
     * @return 存在路径返回 {@code true}；单词为空返回 {@code true}
     */
    public static boolean exist(char[][] board, String word) {
        if (word.isEmpty()) {
            return true;
        }
        if (board == null || board.length == 0) {
            return false;
        }
        for (int row = 0; row < board.length; row++) {
            for (int column = 0; column < board[row].length; column++) {
                if (search(board, row, column, word, 0)) {
                    return true;
                }
            }
        }
        return false;
    }

    private static void placeQueen(int row, int n, int[] columns, boolean[] usedColumn,
                                   boolean[] usedDiagonal, boolean[] usedAntiDiagonal,
                                   List<List<String>> result) {
        if (row == n) {
            result.add(render(columns, n));
            return;
        }
        for (int column = 0; column < n; column++) {
            int diagonal = row + column;
            int antiDiagonal = row - column + n - 1;
            if (usedColumn[column] || usedDiagonal[diagonal] || usedAntiDiagonal[antiDiagonal]) {
                continue;
            }
            columns[row] = column;
            usedColumn[column] = true;
            usedDiagonal[diagonal] = true;
            usedAntiDiagonal[antiDiagonal] = true;

            placeQueen(row + 1, n, columns, usedColumn, usedDiagonal, usedAntiDiagonal, result);

            usedColumn[column] = false;
            usedDiagonal[diagonal] = false;
            usedAntiDiagonal[antiDiagonal] = false;
        }
    }

    private static List<String> render(int[] columns, int n) {
        List<String> board = new ArrayList<>(n);
        for (int column : columns) {
            char[] row = new char[n];
            Arrays.fill(row, '.');
            row[column] = 'Q';
            board.add(new String(row));
        }
        return board;
    }

    private static boolean search(char[][] board, int row, int column, String word, int index) {
        if (index == word.length()) {
            return true;
        }
        if (row < 0 || row >= board.length || column < 0 || column >= board[row].length) {
            return false;
        }
        if (board[row][column] != word.charAt(index)) {
            return false;
        }
        char saved = board[row][column];
        board[row][column] = '\0';
        boolean found = search(board, row + 1, column, word, index + 1)
                || search(board, row - 1, column, word, index + 1)
                || search(board, row, column + 1, word, index + 1)
                || search(board, row, column - 1, word, index + 1);
        board[row][column] = saved;
        return found;
    }
}
