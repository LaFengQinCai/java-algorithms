package com.xy.algorithm.greedy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * {@link JumpGameModels} 的单元测试。
 */
@DisplayName("JumpGameModels 跳跃游戏")
class JumpGameModelsTest {

    @Test
    @DisplayName("能否跳到终点")
    void shouldCheckReachability() {
        assertTrue(JumpGameModels.canJump(new int[]{2, 3, 1, 1, 4}));
        assertFalse(JumpGameModels.canJump(new int[]{3, 2, 1, 0, 4}), "第 3 位是 0，卡住");
        assertTrue(JumpGameModels.canJump(new int[]{0}), "只有一个位置，本身即在终点");
        assertTrue(JumpGameModels.canJump(new int[]{2, 0, 0}));
    }

    @Test
    @DisplayName("中间有 0 但能跨过去")
    void shouldJumpOverZero() {
        assertTrue(JumpGameModels.canJump(new int[]{2, 0, 2, 0, 1}));
    }

    @Test
    @DisplayName("最少跳跃次数")
    void shouldComputeMinJumps() {
        assertEquals(2, JumpGameModels.minJumps(new int[]{2, 3, 1, 1, 4}));
        assertEquals(2, JumpGameModels.minJumps(new int[]{2, 3, 0, 1, 4}));
        assertEquals(0, JumpGameModels.minJumps(new int[]{0}), "已在终点，不需要跳");
        assertEquals(1, JumpGameModels.minJumps(new int[]{1, 1}));
        assertEquals(3, JumpGameModels.minJumps(new int[]{1, 1, 1, 1}));
    }

    @Test
    @DisplayName("空数组抛 IllegalArgumentException")
    void shouldRejectEmptyArray() {
        assertThrows(IllegalArgumentException.class, () -> JumpGameModels.canJump(new int[0]));
        assertThrows(IllegalArgumentException.class, () -> JumpGameModels.minJumps(new int[0]));
    }
}
