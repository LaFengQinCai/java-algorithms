package com.xy.datastructure.tree;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * {@link Trie} 的单元测试。
 */
@DisplayName("Trie 前缀树")
class TrieTest {

    @Test
    @DisplayName("新建时为空")
    void shouldStartEmpty() {
        Trie trie = new Trie();
        assertTrue(trie.isEmpty());
        assertEquals(0, trie.size());
        assertFalse(trie.search("a"));
        assertFalse(trie.startsWith("a"));
    }

    @Test
    @DisplayName("插入后能查到完整单词")
    void shouldSearchInsertedWord() {
        Trie trie = new Trie();
        trie.insert("apple");
        assertTrue(trie.search("apple"));
        assertEquals(1, trie.size());
    }

    @Test
    @DisplayName("前缀存在但本身不是单词时，search 为 false、startsWith 为 true")
    void shouldDistinguishPrefixFromWord() {
        Trie trie = new Trie();
        trie.insert("apple");
        assertTrue(trie.startsWith("app"));
        assertFalse(trie.search("app"), "app 只是前缀，不是被插入的完整单词");
    }

    @Test
    @DisplayName("重复插入同一单词不增加计数")
    void shouldNotCountDuplicates() {
        Trie trie = new Trie();
        trie.insert("cat");
        trie.insert("cat");
        assertEquals(1, trie.size());
    }

    @Test
    @DisplayName("空串是合法单词")
    void shouldSupportEmptyString() {
        Trie trie = new Trie();
        trie.insert("");
        assertEquals(1, trie.size());
        assertTrue(trie.search(""));
        assertTrue(trie.startsWith(""));
        assertTrue(trie.delete(""));
        assertTrue(trie.isEmpty());
    }

    @Test
    @DisplayName("删除单词后 search 为 false，但前缀仍在")
    void shouldDeleteWord() {
        Trie trie = new Trie();
        trie.insert("apple");
        trie.insert("application");
        assertTrue(trie.delete("apple"));
        assertFalse(trie.search("apple"));
        assertTrue(trie.search("application"));
        assertTrue(trie.startsWith("app"));
        assertEquals(1, trie.size());
        assertFalse(trie.delete("apple"), "已删除的单词再次删除返回 false");
    }

    @Test
    @DisplayName("wordsWithPrefix 按字典序返回所有匹配单词")
    void shouldListWordsByPrefix() {
        Trie trie = new Trie();
        for (String word : new String[]{"app", "apple", "apply", "apt", "banana"}) {
            trie.insert(word);
        }
        assertEquals(List.of("app", "apple", "apply"), trie.wordsWithPrefix("app"));
        assertEquals(List.of("app", "apple", "apply", "apt", "banana"), trie.wordsWithPrefix(""));
        assertTrue(trie.wordsWithPrefix("zzz").isEmpty());
    }

    @Test
    @DisplayName("非小写字母抛 IllegalArgumentException")
    void shouldRejectUpperCaseAndNonLetters() {
        Trie trie = new Trie();
        assertThrows(IllegalArgumentException.class, () -> trie.insert("Apple"));
        assertThrows(IllegalArgumentException.class, () -> trie.startsWith("a1"));
    }

    @Test
    @DisplayName("共享前缀的单词互不干扰")
    void shouldSharePrefixesIndependently() {
        Trie trie = new Trie();
        for (String word : new String[]{"car", "card", "care", "careful"}) {
            trie.insert(word);
        }
        assertEquals(4, trie.size());
        assertTrue(trie.search("car"));
        assertTrue(trie.search("care"));
        assertTrue(trie.search("careful"));
        assertFalse(trie.search("cars"));
        assertTrue(trie.delete("care"));
        assertTrue(trie.search("car"));
        assertTrue(trie.search("careful"));
        assertFalse(trie.search("care"));
    }
}
