package dynamicProgramming;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * 139.单词拆分
 * 给你一个字符串 s 和一个字符串列表 wordDict 作为字典，判定 s 是否可以由空格拆分为一个或多个在字典中出现的单词。
 * 说明：拆分时可以重复使用字典中的单词。你可以假设字典中没有重复的单词。
 *
 * 示例 1：
 * 输入: s = "leetcode", wordDict = ["leet", "code"]
 * 输出: true
 * 解释: 返回 true 因为 "leetcode" 可以被拆分成 "leet code"。
 *
 * 示例 2：
 * 输入: s = "applepenapple", wordDict = ["apple", "pen"]
 * 输出: true
 * 解释: 返回 true 因为 "applepenapple" 可以被拆分成 "apple pen apple"。
 *      注意你可以重复使用字典中的单词。
 *
 * 示例 3：
 * 输入: s = "catsandog", wordDict = ["cats", "dog", "sand", "and", "cat"]
 * 输出: false
 *
 * 英文：
 * Given a string s and a dictionary of strings wordDict, return true if s can be segmented into a space-separated
 * sequence of one or more dictionary words.
 * Note that the same word in the dictionary may be reused multiple times in the segmentation.
 *
 * 思路：
 * 动态规划，dp[i]表示s的前i个字符能否被wordDict拆分
 */

public class WordBreak {
    public boolean wordBreak(String s, List<String> wordDict) {
        Set<String> dict = new HashSet<>(wordDict);
        boolean[] dp = new boolean[s.length() + 1]; //0-i是否能被拆分
        dp[0] = true;
        for (int i = 1; i <= s.length(); i++) {
            for(int j=0;j<i;j++){
                if(dp[j]&&dict.contains(s.substring(j,i))){ //如果以j-i能被拆分且j-i在字典中
                    dp[i]=true;
                    break;
                }
            }

        }
        return dp[s.length()];
    }
}
