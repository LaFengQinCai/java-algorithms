package com.xy.datastructure.hash;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * {@link ChainedHashMap} 的单元测试。
 */
@DisplayName("ChainedHashMap 链地址法哈希表")
class ChainedHashMapTest {

    /** 哈希值固定为 7 的键，用来制造冲突。 */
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

        @Override
        public String toString() {
            return "K" + id;
        }
    }

    @Test
    @DisplayName("新建时为空，容量为默认的 16")
    void shouldStartEmpty() {
        ChainedHashMap<String, Integer> map = new ChainedHashMap<>();
        assertTrue(map.isEmpty());
        assertEquals(0, map.size());
        assertEquals(16, map.capacity());
    }

    @Test
    @DisplayName("put / get 基本读写")
    void shouldPutAndGet() {
        ChainedHashMap<String, Integer> map = new ChainedHashMap<>();
        assertNull(map.put("a", 1));
        map.put("b", 2);
        assertEquals(1, map.get("a"));
        assertEquals(2, map.get("b"));
        assertNull(map.get("c"));
        assertEquals(2, map.size());
    }

    @Test
    @DisplayName("键已存在时覆盖，并返回旧值")
    void shouldReturnOldValueOnOverwrite() {
        ChainedHashMap<String, Integer> map = new ChainedHashMap<>();
        map.put("a", 1);
        assertEquals(1, map.put("a", 100));
        assertEquals(100, map.get("a"));
        assertEquals(1, map.size());
    }

    @Test
    @DisplayName("支持 null 键")
    void shouldSupportNullKey() {
        ChainedHashMap<String, Integer> map = new ChainedHashMap<>();
        map.put(null, 42);
        assertEquals(42, map.get(null));
        assertTrue(map.containsKey(null));
        assertEquals(42, map.remove(null));
        assertNull(map.get(null));
    }

    @Test
    @DisplayName("remove 与 containsKey")
    void shouldRemoveAndCheckPresence() {
        ChainedHashMap<String, Integer> map = new ChainedHashMap<>();
        map.put("a", 1);
        map.put("b", 2);
        assertTrue(map.containsKey("a"));
        assertEquals(1, map.remove("a"));
        assertFalse(map.containsKey("a"));
        assertNull(map.remove("a"));
        assertEquals(1, map.size());
    }

    @Test
    @DisplayName("getOrDefault 在键缺失时返回默认值")
    void shouldReturnDefaultValue() {
        ChainedHashMap<String, Integer> map = new ChainedHashMap<>();
        map.put("a", 1);
        assertEquals(1, map.getOrDefault("a", 0));
        assertEquals(0, map.getOrDefault("missing", 0));
    }

    @Test
    @DisplayName("元素超过 负载因子阈值 后容量翻倍")
    void shouldGrowWhenOverLoadFactor() {
        ChainedHashMap<Integer, Integer> map = new ChainedHashMap<>();
        for (int i = 0; i < 20; i++) {
            map.put(i, i * 2);
        }
        assertEquals(32, map.capacity());
        assertEquals(20, map.size());
        for (int i = 0; i < 20; i++) {
            assertEquals(i * 2, map.get(i));
        }
    }

    @Test
    @DisplayName("哈希值相同的键落在同一个桶里，全部仍可正确读写")
    void shouldHandleCollisions() {
        ChainedHashMap<FixedHash, Integer> map = new ChainedHashMap<>();
        for (int i = 0; i < 5; i++) {
            map.put(new FixedHash(i), i * 10);
        }
        assertEquals(5, map.size());
        int maxBucket = 0;
        for (int i = 0; i < map.capacity(); i++) {
            maxBucket = Math.max(maxBucket, map.bucketSize(i));
        }
        assertEquals(5, maxBucket, "5 个同哈希键应该挂在同一条链上");

        for (int i = 0; i < 5; i++) {
            assertEquals(i * 10, map.get(new FixedHash(i)));
        }
        assertEquals(20, map.remove(new FixedHash(2)));
        assertNull(map.get(new FixedHash(2)));
        assertEquals(4, map.size());
    }

    @Test
    @DisplayName("keys 导出的键数量与 size 一致")
    void shouldExportAllKeys() {
        ChainedHashMap<Integer, String> map = new ChainedHashMap<>();
        for (int i = 0; i < 10; i++) {
            map.put(i, "v" + i);
        }
        List<Integer> keys = map.keys();
        assertEquals(10, keys.size());
        assertTrue(keys.containsAll(List.of(0, 1, 2, 3, 4, 5, 6, 7, 8, 9)));
    }

    @Test
    @DisplayName("clear 之后可继续使用")
    void shouldWorkAfterClear() {
        ChainedHashMap<String, Integer> map = new ChainedHashMap<>();
        map.put("a", 1);
        map.clear();
        assertTrue(map.isEmpty());
        assertEquals(16, map.capacity());
        map.put("b", 2);
        assertEquals(2, map.get("b"));
    }
}
