package gridCate;

/**
 * 208. 实现 Trie (前缀树)
 * * Trie（发音为 "try"）或者说前缀树是一种树形数据结构，用于高效存储和检索字符串集合中的键。
 * * 典型应用包括自动补全和拼写检查。
 * * 请你实现 Trie 类：
 * * 1. Trie() 初始化前缀树对象。
 * * 2. void insert(String word) 向前缀树中插入字符串 word 。
 * * 3. boolean search(String word) 如果字符串 word 在前缀树中，返回 true（即，在检索之前已经插入）；否则，返回 false 。
 * * 4. boolean startsWith(String prefix) 如果之前已经插入的字符串 word 的前缀之一为 prefix ，返回 true ；否则，返回 false 。
 * * * 示例：
 * * * 输入
 * * * ["Trie", "insert", "search", "search", "startsWith", "insert", "search"]
 * * * [[], ["apple"], ["apple"], ["app"], ["app"], ["app"], ["app"]]
 * * * 输出
 * * * [null, null, true, false, true, null, true]
 * * * 解释
 * * * Trie trie = new Trie();
 * * * trie.insert("apple");
 * * * trie.search("apple");   // 返回 True
 * * * trie.search("app");     // 返回 False
 * * * trie.startsWith("app"); // 返回 True
 * * * trie.insert("app");
 * * * trie.search("app");     // 返回 True
 * 英文：
 * * Implement a trie with insert, search, and startsWith methods.
 * * A trie (pronounced as "try") or prefix tree is a tree data structure
 * * used to efficiently store and retrieve keys in a dataset of strings.
 * * There are various applications of this data structure, such as autocomplete and spellchecker.
 * * Implement the Trie class:
 * * 1. Trie() Initializes the trie object.
 * * 2. void insert(String word) Inserts the string word into the trie.
 * * 3. boolean search(String word) Returns true if the string word is in the
 * * trie (i.e., was inserted before), and false otherwise.
 * * 4. boolean startsWith(String prefix) Returns true if there is a previously
 * * inserted string word that has the prefix prefix, and false otherwise.
 * * * Example:
 * * * Input
 * * * ["Trie", "insert", "search", "search", "startsWith", "insert", "search"]
 * * * [[], ["apple"], ["apple"], ["app"], ["app"], ["app"], ["app"]]
 * * * Output
 * * * [null, null, true, false, true, null, true]
 *
 *
 */

public class Trie {
    private Trie[] children; // 每个节点的子节点数组，假设只包含小写字母 a-z
    private boolean isEnd; // 标记是否为某个单词的结尾

    public Trie() {
        children = new Trie[26]; // 初始化子节点数组
        isEnd = false; // 初始化为非结尾

    }

    public void insert(String word) {
        Trie node = this; // 从根节点开始插入
        for (int i = 0; i < word.length(); i++) { // 遍历单词的每个字符
            char ch = word.charAt(i);
            int index = ch - 'a';
            if (node.children[index] == null) { // 如果子节点不存在，则创建一个新的子节点
                node.children[index] = new Trie();
            }
            node = node.children[index]; // 移动到子节点
        }
        node.isEnd = true; // 标记单词的结尾
    }

    public boolean search(String word) { // 搜索单词是否存在
        Trie node = searchPrefix(word);
        return node != null && node.isEnd;

    }

    public boolean startsWith(String prefix) { // 搜索前缀是否存在
        return searchPrefix(prefix) != null;

    }

    private Trie searchPrefix(String prefix) {
        Trie node = this;
        for (int i = 0; i < prefix.length(); i++) { // 遍历前缀的每个字符
            char ch = prefix.charAt(i);
            int index = ch - 'a';
            if (node.children[index] == null) { // 如果子节点不存在，则前缀不存在
                return null;
            }
            node = node.children[index]; // 移动到子节点
        }

        return node; // 返回前缀的最后一个节点

    }
}
