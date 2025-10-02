package strs;
/**
 * 给你一个字符串数组，请你将 字母异位词 组合在一起。可以按任意顺序返回结果列表。
 *
 * given an array of strings strs, group the anagrams(异位) together. You can return the answer in any order.
 *
 *
 * 示例
 *
 * 输入: strs = ["eat", "tea", "tan", "ate", "nat", "bat"]
 *
 * 输出: [["bat"],["nat","tan"],["ate","eat","tea"]]
 *
 * 解释：
 *
 * 在 strs 中没有字符串可以通过重新排列来形成 "bat"。
 * 字符串 "nat" 和 "tan" 是字母异位词，因为它们可以重新排列以形成彼此。
 * 字符串 "ate" ，"eat" 和 "tea" 是字母异位词，因为它们可以重新排列以形成彼此。
 *
 * 思路:
 * 1. 使用一个Map来存储排序后的字符串作为key，原字符串作为value的List。
 * 2. 对每个字符串进行排序，将排序后的字符串作为key，原字符串添加到对应的List中。
 * 3. 最后将Map中的所有List转换为一个List并返回。
 * 时间复杂度为O(n * k log k)，其中n是字符串数组的长度，k是字符串的平均长度。
 */

import java.util.*;

public class GroupAnagrams {
    public List<List<String>> groupAnagrams(String[] strs) {
        //使用一个Map来存储排序后的字符串作为key，原字符串作为value的List

        Map<String,List<String>> map = new HashMap<>();

        for (String str : strs) {
            char[] chars =str.toCharArray();
            Arrays.sort(chars);
            String sortedStr = new String(chars);  //排序

            map.computeIfAbsent(sortedStr,k->new ArrayList<String>()).add(str); //如果map中没有sortedStr对应的List，则创建一个新的List并添加到map中
        }

        return new ArrayList<>(map.values());

    }

}
