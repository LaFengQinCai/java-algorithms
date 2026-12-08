package com.xy.datastructure.hash;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * {@link OpenAddressingHashMap} 的单元测试，重点覆盖探测链与墓碑。
 */
@DisplayName("OpenAddressingHashMap 开放寻址哈希表")
class OpenAddressingHashMapTest {

    /** 哈希值固定为 7 的键，用来强制线性探测。 */
    private static final class FixedHash {

        private final int id;

        FixedHash(int id) {
            this.id = id;
        }

        @Override
        public boolean equals(Object o) {
            return o instanceof FixedHash other && other.id == id;
        }

        @Override
        public int hashCode() {
            return 7;
        }
    }

    @Test
    @DisplayName("新建时为空，容量为默认的 16")
    void shouldStartEmpty() {
        OpenAddressingHashMap<String, Integer> map = new OpenAddressingHashMap<>();
        assertTrue(map.isEmpty());
        assertEquals(0, map.size());
        assertEquals(16, map.capacity());
        assertEquals(0, map.deletedCount());
    }

    @Test
    @DisplayName("put / get / remove 基本读写")
    void shouldPutGetRemove() {
        OpenAddressingHashMap<String, Integer> map = new OpenAddressingHashMap<>();
        assertNull(map.put("a", 1));
        map.put("b", 2);
        assertEquals(1, map.get("a"));
        assertEquals(2, map.get("b"));
        assertEquals(1, map.remove("a"));
        assertNull(map.get("a"));
        assertEquals(1, map.size());
    }

    @Test
    @DisplayName("null 键抛 NullPointerException")
    void shouldRejectNullKey() {
        OpenAddressingHashMap<String, Integer> map = new OpenAddressingHashMap<>();
        assertThrows(NullPointerException.class, () -> map.put(null, 1));
    }

    @Test
    @DisplayName("相同哈希的键连续探测，全部可正确读写")
    void shouldProbeLinearlyOnCollision() {
        OpenAddressingHashMap<FixedHash, Integer> map = new OpenAddressingHashMap<>();
        for (int i = 0; i < 5; i++) {
            map.put(new FixedHash(i), i * 10);
        }
        assertEquals(5, map.size());
        for (int i = 0; i < 5; i++) {
            assertEquals(i * 10, map.get(new FixedHash(i)));
        }
    }

    @Test
    @DisplayName("删除中间元素后，排在它后面的同哈希键仍能查到（墓碑的作用）")
    void shouldKeepProbeChainAliveAfterRemoval() {
        OpenAddressingHashMap<FixedHash, Integer> map = new OpenAddressingHashMap<>();
        for (int i = 0; i < 5; i++) {
            map.put(new FixedHash(i), i * 10);
        }
        assertEquals(10, map.remove(new FixedHash(1)));
        assertEquals(1, map.deletedCount());

        assertEquals(0, map.get(new FixedHash(0)));
        assertEquals(20, map.get(new FixedHash(2)));
        assertEquals(30, map.get(new FixedHash(3)));
        assertEquals(40, map.get(new FixedHash(4)));
        assertNull(map.get(new FixedHash(1)));
    }

    @Test
    @DisplayName("插入时优先复用墓碑，墓碑数量回落")
    void shouldReuseTombstoneOnInsert() {
        OpenAddressingHashMap<FixedHash, Integer> map = new OpenAddressingHashMap<>();
        for (int i = 0; i < 5; i++) {
            map.put(new FixedHash(i), i * 10);
        }
        map.remove(new FixedHash(1));
        assertEquals(1, map.deletedCount());

        map.put(new FixedHash(9), 90);
        assertEquals(0, map.deletedCount(), "新键应复用墓碑槽位");
        assertEquals(5, map.size());
        assertEquals(90, map.get(new FixedHash(9)));
    }

    @Test
    @DisplayName("负载因子触发重建，所有元素保留")
    void shouldGrowAndKeepAllElements() {
        OpenAddressingHashMap<Integer, Integer> map = new OpenAddressingHashMap<>();
        for (int i = 0; i < 20; i++) {
            map.put(i, i * 3);
        }
        assertTrue(map.capacity() > 16, "容量应该已经翻倍");
        assertEquals(20, map.size());
        for (int i = 0; i < 20; i++) {
            assertEquals(i * 3, map.get(i));
        }
    }

    @Test
    @DisplayName("删除不存在的键返回 null 且不改变墓碑")
    void shouldIgnoreRemovalOfMissingKey() {
        OpenAddressingHashMap<String, Integer> map = new OpenAddressingHashMap<>();
        map.put("a", 1);
        assertNull(map.remove("zzz"));
        assertEquals(0, map.deletedCount());
        assertEquals(1, map.size());
    }

    @Test
    @DisplayName("clear 之后墓碑一并清空")
    void shouldClearTombstones() {
        OpenAddressingHashMap<FixedHash, Integer> map = new OpenAddressingHashMap<>();
        map.put(new FixedHash(1), 10);
        map.remove(new FixedHash(1));
        assertEquals(1, map.deletedCount());

        map.clear();
        assertTrue(map.isEmpty());
        assertEquals(0, map.deletedCount());
        map.put(new FixedHash(2), 20);
        assertEquals(20, map.get(new FixedHash(2)));
    }

    @Test
    @DisplayName("containsKey 与覆盖写返回旧值")
    void shouldSupportContainsKeyAndOverwrite() {
        OpenAddressingHashMap<String, Integer> map = new OpenAddressingHashMap<>();
        map.put("k", 1);
        assertTrue(map.containsKey("k"));
        assertTrue(!map.containsKey("nope"));
        assertEquals(1, map.put("k", 2));
        assertEquals(2, map.get("k"));
        assertEquals(1, map.size());
    }
}
