package com.xy.datastructure.hash;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * {@link LruCache} 的单元测试。
 */
@DisplayName("LruCache 最近最少使用缓存")
class LruCacheTest {

    @Test
    @DisplayName("容量非正抛 IllegalArgumentException")
    void shouldRejectNonPositiveCapacity() {
        assertThrows(IllegalArgumentException.class, () -> new LruCache<String, Integer>(0));
        assertThrows(IllegalArgumentException.class, () -> new LruCache<String, Integer>(-1));
    }

    @Test
    @DisplayName("put / get 基本读写")
    void shouldPutAndGet() {
        LruCache<String, Integer> cache = new LruCache<>(3);
        cache.put("a", 1);
        cache.put("b", 2);
        assertEquals(1, cache.get("a"));
        assertEquals(2, cache.get("b"));
        assertNull(cache.get("c"));
        assertEquals(2, cache.size());
        assertEquals(3, cache.capacity());
    }

    @Test
    @DisplayName("容量满时淘汰最久未使用的键")
    void shouldEvictLeastRecentlyUsed() {
        LruCache<String, Integer> cache = new LruCache<>(2);
        cache.put("a", 1);
        cache.put("b", 2);
        cache.put("c", 3);
        assertNull(cache.get("a"), "a 是最久未使用的，应被淘汰");
        assertEquals(2, cache.get("b"));
        assertEquals(3, cache.get("c"));
        assertEquals(2, cache.size());
    }

    @Test
    @DisplayName("get 会刷新使用顺序，被访问过的键不再优先淘汰")
    void shouldRefreshOrderOnGet() {
        LruCache<String, Integer> cache = new LruCache<>(2);
        cache.put("a", 1);
        cache.put("b", 2);
        cache.get("a");
        cache.put("c", 3);
        assertEquals(1, cache.get("a"), "a 刚被访问过，不该淘汰");
        assertNull(cache.get("b"), "b 才是最久未使用的");
    }

    @Test
    @DisplayName("put 已存在的键只更新值，不淘汰其他元素")
    void shouldUpdateExistingKey() {
        LruCache<String, Integer> cache = new LruCache<>(2);
        cache.put("a", 1);
        cache.put("b", 2);
        cache.put("a", 100);
        assertEquals(100, cache.get("a"));
        assertEquals(2, cache.get("b"));
        assertEquals(2, cache.size());
    }

    @Test
    @DisplayName("keysByRecentUse 反映访问顺序：最近使用在前")
    void shouldExposeRecentUseOrder() {
        LruCache<String, Integer> cache = new LruCache<>(3);
        cache.put("a", 1);
        cache.put("b", 2);
        cache.put("c", 3);
        assertEquals(List.of("c", "b", "a"), cache.keysByRecentUse());

        cache.get("a");
        assertEquals(List.of("a", "c", "b"), cache.keysByRecentUse());
    }

    @Test
    @DisplayName("containsKey 不改变使用顺序")
    void shouldNotRefreshOrderOnContainsKey() {
        LruCache<String, Integer> cache = new LruCache<>(2);
        cache.put("a", 1);
        cache.put("b", 2);
        assertTrue(cache.containsKey("a"));
        assertFalse(cache.containsKey("zzz"));
        assertEquals(List.of("b", "a"), cache.keysByRecentUse());
    }

    @Test
    @DisplayName("容量为 1 时每次写入都替换上一个")
    void shouldWorkWithCapacityOne() {
        LruCache<String, Integer> cache = new LruCache<>(1);
        cache.put("a", 1);
        cache.put("b", 2);
        assertNull(cache.get("a"));
        assertEquals(2, cache.get("b"));
        assertEquals(1, cache.size());
    }

    @Test
    @DisplayName("反复读写不会让链表结构损坏")
    void shouldSurviveManyOperations() {
        LruCache<Integer, Integer> cache = new LruCache<>(50);
        for (int i = 0; i < 500; i++) {
            cache.put(i, i);
            if (i % 3 == 0) {
                cache.get(i / 2);
            }
        }
        assertEquals(50, cache.size());
        List<Integer> keys = cache.keysByRecentUse();
        assertEquals(50, keys.size());
        assertEquals(499, keys.get(0), "最后一次写入的键应最近使用");
    }
}
