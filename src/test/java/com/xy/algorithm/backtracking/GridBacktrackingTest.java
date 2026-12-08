package com.xy.algorithm.backtracking;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * {@link GridBacktracking} 的单元测试。
 */
@DisplayName("GridBacktracking 网格与棋盘回溯")
class GridBacktrackingTest {

    @Test
    @DisplayName("4 皇后有 2 个解，8 皇后有 92 个解")
    void shouldSolveNQueens() {
        assertEquals(2, GridBacktracking.solveNQueens(4).size());
        assertEquals(92, GridBacktracking.solveNQueens(8).size());
        assertEquals(1, GridBacktracking.solveNQueens(1).size());
        assertTrue(GridBacktracking.solveNQueens(2).isEmpty(), "2 皇后无解");
        assertTrue(GridBacktracking.solveNQueens(3).isEmpty(), "3 皇后无解");
        assertTrue(GridBacktracking.solveNQueens(0).isEmpty());
    }

    @Test
    @DisplayName("N 皇后的每个解都必须合法（不同行/列/对角线）")
    void shouldProduceValidBoards() {
        for (List<String> board : GridBacktracking.solveNQueens(6)) {
            assertEquals(6, board.size());
            int[] columns = new int[6];
            for (int row = 0; row < 6; row++) {
                String line = board.get(row);
                assertEquals(6, line.length());
                assertEquals(1, line.chars().filter(c -> c == 'Q').count(), "每行恰好一个皇后");
                columns[row] = line.indexOf('Q');
            }
            for (int i = 0; i < 6; i++) {
                for (int j = i + 1; j < 6; j++) {
                    assertTrue(columns[i] != columns[j], "同一列冲突");
                    assertTrue(Math.abs(columns[i] - columns[j]) != j - i, "对角线冲突");
                }
            }
        }
    }

    @Test
    @DisplayName("单词搜索：命中与不命中")
    void shouldFindWordInGrid() {
        char[][] board = {
                {'A', 'B', 'C', 'E'},
                {'S', 'F', 'C', 'S'},
                {'A', 'D', 'E', 'E'}};
        assertTrue(GridBacktracking.exist(board, "ABCCED"));
        assertTrue(GridBacktracking.exist(board, "SEE"));
        assertFalse(GridBacktracking.exist(board, "ABCB"));
        assertFalse(GridBacktracking.exist(board, "ZZZ"));
        assertTrue(GridBacktracking.exist(board, ""), "空单词视为命中");
    }

    @Test
    @DisplayName("单词搜索：回溯后棋盘必须原样还原")
    void shouldRestoreBoardAfterSearch() {
        char[][] board = {
                {'A', 'B'},
                {'C', 'D'}};
        char[][] snapshot = {
                {'A', 'B'},
                {'C', 'D'}};
        GridBacktracking.exist(board, "ABDC");
        for (int row = 0; row < board.length; row++) {
            assertArrayEquals(snapshot[row], board[row]);
        }
    }

    @Test
    @DisplayName("单词搜索：单格棋盘与空棋盘")
    void shouldHandleSmallBoards() {
        assertTrue(GridBacktracking.exist(new char[][]{{'A'}}, "A"));
        assertFalse(GridBacktracking.exist(new char[][]{{'A'}}, "B"));
        assertFalse(GridBacktracking.exist(new char[0][], "A"));
    }
}
