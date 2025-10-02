package backtracking;


import java.util.HashMap;
import java.util.Map;

/**
 * 现有一串神秘的密文 ciphertext，经调查，密文的特点和规则如下：
 *
 * 密文由非负整数组成
 * 数字 0-25 分别对应字母 a-z
 * 请根据上述规则将密文 ciphertext 解密为字母，并返回共有多少种解密结果。
 */


public class CrackNumber {

    public static void main(String[] args) {
        System.out.println(crackNumber(216612));

    }

    public static int crackNumber(int ciphertext) {
        String str = String.valueOf(ciphertext);
        Map<Integer, Integer> memo = new HashMap<>();
        return addNum(0, str, memo);

    }

    public static int addNum(int index, String str, Map<Integer, Integer> memo) {
        if (index == str.length()) return 1;
        if (memo.containsKey(index)) return memo.get(index);
        int total = 0;

        total += addNum(index + 1, str, memo);

        if (index + 1 < str.length()) {
            String sub = str.substring(index, index + 2);
            if (sub.compareTo("25") <= 0 && sub.compareTo("10") >= 0) total += addNum(index + 2, str, memo);
        }

        memo.put(index, total);
        return total;

    }

}
