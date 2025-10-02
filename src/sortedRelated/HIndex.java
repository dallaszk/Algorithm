package sortedRelated;

import java.util.Arrays;

/**
 * 给定一个数组 citations（其中 citations[i] 表示第 i 篇论文被引用的次数），
 * 返回 h-指数（h-index）的值。
 * h-指数的定义是：一个科学家的 h-指数是指其发表的至少 h 篇论文被引用了至少 h 次。
 * 例如，如果一个科学家有 5 篇论文被引用了 6、5、3、1 和 0 次，
 * 那么他的 h-指数为 3，因为他有 3 篇论文被引用了至少 3 次。
 *
 * 思路：
 * 1. 首先对 citations 数组进行排序。
 * * 2. 使用一个变量 h 来记录当前的 h-指数。
 * * 3. 从数组的末尾开始遍历，如果当前的 h-指数小于 citations[i]，则 h-指数加 1。
 * * 4. 如果当前的 h-指数大于等于 citations[i]，则停止遍历。
 */

public class HIndex {
    public int hIndex(int[] citations) {
        Arrays.sort(citations);
        int h = 0, i = citations.length - 1;
        while (i >= 0 && h < citations[i]) {
            h++;
            i--;
        }
        return h;
    }
}
