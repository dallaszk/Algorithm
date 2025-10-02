package doublePoint;

import java.util.HashMap;
import java.util.Map;

/**
 * 给定一个整数数组 nums，编写一个函数将所有 0 移动到数组的末尾，同时保持非零元素的相对顺序。
 * * 请注意，必须在不复制数组的情况下操作数组。
 * <p>
 * <p>
 * * 思路：双指针
 * 不是零的往前放，最后补零到末尾
 *
 * Given an integer array nums, move all 0's to the end of it while maintaining the relative order of the non-zero elements.
 *
 * Note that you must do this in-place without making a copy of the array.
 */

public class MoveZeroes {
    public void moveZeroes(int[] nums) {
        int cur = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                nums[cur] = nums[i];
                cur++;
            }
        }

        for (; cur < nums.length; cur++) {
            nums[cur] = 0;
        }

    }

    public static int func(String[] str, char[] target){
        Map<Character, Integer> map = new HashMap<>();
        for (char c : target) {
            if(map.containsKey(c)){
                map.put(c, map.get(c) + 1);
            } else {
                map.put(c, 1);
            }
        }

        for (String s : str) {
            char[] charArray = s.toCharArray();
            for(int i=0;i<charArray.length;i++){
                if(map.containsKey(charArray[i])){
                    int count = map.get(charArray[i]);
                    if(count == 1){
                        map.remove(charArray[i]);
                    } else {
                        map.put(charArray[i], count - 1);
                    }
                }
            }
        }

        return 0;
    }
}
