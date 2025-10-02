package strs;

/**
 * 给你一个有序数组 nums ，请你 原地 删除重复出现的元素，使得出现次数超过两次的元素只出现两次 ，返回删除后数组的新长度。
 *
 * 不要使用额外的数组空间，你必须在 原地 修改输入数组 并在使用 O(1) 额外空间的条件下完成。
 *
 */
public class DeleteSortedArrRepeat {
    //快慢指针，i是慢指针且充当计数，num是快指针
    public int removeDuplicates(int[] nums) {
        int i = 0;
        for (int num : nums) {
            if (i < 2 || num > nums[i - 2]) {
                nums[i++] = num; //如果不同或者i<2替换,否则说明重复元素超过2慢指针不动快指针+1
            }
        }
        return i;
    }
}
