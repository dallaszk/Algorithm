package Recursion;

/**
 * 给你一个整数数组 nums 。玩家 1 和玩家 2 基于这个数组设计了一个游戏。
 *
 * 玩家 1 和玩家 2 轮流进行自己的回合，玩家 1 先手。开始时，两个玩家的初始分值都是 0 。每一回合，玩家从数组的任意一端取一个数字（即，nums[0] 或 nums[nums.length - 1]），取到的数字将会从数组中移除（数组长度减 1 ）。玩家选中的数字将会加到他的得分上。当数组中没有剩余数字可取时，游戏结束。
 *
 * 如果玩家 1 能成为赢家，返回 true 。如果两个玩家得分相等，同样认为玩家 1 是游戏的赢家，也返回 true 。你可以假设每个玩家的玩法都会使他的分数最大化。
 */

/**
 * 首先，这题有一个标签是极小化极大（Minimax），带这个标签的题目并不多，但通常有一个范式：
 *
 * A，B轮流进行某种决策，且决策间是相互竞争关系。假定A先进行决策。
 * A，B都符合理性人假设。更确切地说，每一次决策都会选出当前最优的方案（而不会在意已经做过的决策）。
 * 1和2共同反映了极小化极大（Minimax）的定义，即此消彼长——第一轮A决策极大化A自己的收益，同时间接极小化了B的收益；第二轮B则相反，如此往复；2间接确保了最优子结构的存在。仔细思考会发现这里面有一件事是重复进行的，那就是决策本身——决策者只有两个可能的决策，并且他会选择让自己优势最大化的那个。
 */

public class PredictTheWinner {
    public boolean predictTheWinner(int[] nums) {
        return total(0, nums.length - 1, nums) >= 0;
    }

    public int total(int start, int end, int[] nums) {
        if (start == end) {
            return nums[start];
        }
        int startScore = nums[start] - total(start + 1, end, nums);
        int endScore = nums[end] - total(start, end - 1, nums);
        return Math.max(startScore, endScore);
    }

}
