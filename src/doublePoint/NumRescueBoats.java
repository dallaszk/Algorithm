package doublePoint;

import java.util.Arrays;

/**
 *
 * 给定一个数组 people，people[i] 表示第 i 个人的体重。每艘船可以承载的最大重量为 limit。
 * * 每艘船最多可以同时载两个人，但不能超过最大承载重量。
 * * 返回载完所有人所需的最小船数。
 * ans:
 * * 思路：双指针
 * * 1. 首先对 people 数组进行排序。
 * * * 2. 使用两个指针，light 指向最轻的人，heavy 指向最重的人。
 * * * 3. 如果 light 和 heavy 的体重之和小于等于 limit，则可以将这两个人放在同一艘船上，light 向右移动一位，heavy 向左移动一位。
 * * * * 4. 如果 light 和 heavy 的体重之和大于 limit，则只能将最重的人放在一艘船上，heavy 向左移动一位。
 * * * 5. 每次操作都增加船的数量 ans。
 * * * 6. 重复以上步骤，直到 light 超过 heavy。
 */

public class NumRescueBoats {
    /**
     * * 思路：双指针
     * @param people
     * @param limit
     * @return
     */
    public int numRescueBoats(int[] people, int limit) {
        int ans = 0;
        Arrays.sort(people);
        int light = 0, heavy = people.length - 1;
        while (light <= heavy) {
            if (people[light] + people[heavy] <= limit) {
                light++;
            }
            heavy--;
            ans++;
        }


        return ans;
    }
}
