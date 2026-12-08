package com.xy.datastructure.tree;

import java.util.ArrayList;
import java.util.List;

/**
 * 手写前缀树 / 字典树（Trie）。
 *
 * <p>结构：每个节点代表一个字符，从根到某节点的路径就是一个前缀。节点上有个布尔标记表示
 * 「是否有单词在这里结束」。查一个长度为 L 的字符串只需要走 L 步，与树里存了多少单词无关。
 *
 * <p>本实现只支持小写英文字母，所以每个节点的孩子用长度 26 的数组而不是 {@code HashMap}：
 * 空间换时间，定位孩子是纯数组下标访问。代价是每个节点固定占 26 个引用，
 * 词汇表更大时应该换成 {@code HashMap<Character, Node>}。
 *
 * <p>典型用途：前缀匹配（搜索框联想）、单词自动补全、拼写检查、敏感词过滤。
 *
 * <p>操作复杂度：插入/查找/前缀判断都是 O(L)（L 为字符串长度），
 * 空间 O(总字符数 × 26)。
 */
public class Trie {

    private static final int ALPHABET_SIZE = 26;

    private static final class Node {

        /** 孩子节点，下标 0 对应 'a'。 */
        final Node[] children = new Node[ALPHABET_SIZE];

        /** 是否有单词在此节点结束。 */
        boolean endOfWord;
    }

    private final Node root = new Node();

    private int size;

    /**
     * 单词数量（重复插入不累加）。
     *
     * @return 不同单词的个数
     */
    public int size() {
        return size;
    }

    /**
     * 是否为空。
     *
     * @return 无单词返回 {@code true}
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * 插入单词。
     *
     * @param word 只含小写字母的单词，允许空串
     * @throws IllegalArgumentException 含非小写字母时抛出
     */
    public void insert(String word) {
        Node node = root;
        for (int i = 0; i < word.length(); i++) {
            int index = indexOf(word.charAt(i));
            if (node.children[index] == null) {
                node.children[index] = new Node();
            }
            node = node.children[index];
        }
        if (!node.endOfWord) {
            node.endOfWord = true;
            size++;
        }
    }

    /**
     * 是否存在这个完整单词。
     *
     * @param word 待查单词
     * @return 存在返回 {@code true}
     */
    public boolean search(String word) {
        Node node = find(word);
        return node != null && node.endOfWord;
    }

    /**
     * 是否存在以该字符串为前缀的单词。
     *
     * @param prefix 前缀
     * @return 存在返回 {@code true}
     */
    public boolean startsWith(String prefix) {
        return find(prefix) != null;
    }

    /**
     * 删除单词。
     *
     * @param word 待删除单词
     * @return 删除成功返回 {@code true}，单词不存在返回 {@code false}
     */
    public boolean delete(String word) {
        Node node = find(word);
        if (node == null || !node.endOfWord) {
            return false;
        }
        node.endOfWord = false;
        size--;
        return true;
    }

    /**
     * 所有以给定前缀开头的单词，按字典序返回。
     *
     * @param prefix 前缀
     * @return 单词列表；无匹配返回空列表
     */
    public List<String> wordsWithPrefix(String prefix) {
        List<String> result = new ArrayList<>();
        Node node = find(prefix);
        if (node == null) {
            return result;
        }
        collect(node, new StringBuilder(prefix), result);
        return result;
    }

    private Node find(String prefix) {
        // 先整体校验字符，再遍历。否则中途遇到 null 孩子提前返回，非法字符就检查不到。
        for (int i = 0; i < prefix.length(); i++) {
            indexOf(prefix.charAt(i));
        }
        Node node = root;
        for (int i = 0; i < prefix.length(); i++) {
            int index = indexOf(prefix.charAt(i));
            node = node.children[index];
            if (node == null) {
                return null;
            }
        }
        return node;
    }

    /** 深度优先收集，孩子按下标顺序遍历，因此结果天然是字典序。 */
    private void collect(Node node, StringBuilder path, List<String> result) {
        if (node.endOfWord) {
            result.add(path.toString());
        }
        for (int i = 0; i < ALPHABET_SIZE; i++) {
            if (node.children[i] != null) {
                path.append((char) ('a' + i));
                collect(node.children[i], path, result);
                path.deleteCharAt(path.length() - 1);
            }
        }
    }

    private int indexOf(char c) {
        int index = c - 'a';
        if (index < 0 || index >= ALPHABET_SIZE) {
            throw new IllegalArgumentException("只支持小写英文字母，遇到: " + c);
        }
        return index;
    }
}
