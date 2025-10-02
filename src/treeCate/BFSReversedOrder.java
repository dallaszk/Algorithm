package treeCate;

import java.util.*;

public class BFSReversedOrder {
    class Solution {
        public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
            List<List<Integer>> ans = new LinkedList<List<Integer>>();
            if (root == null) {
                return ans;
            }
            Queue<TreeNode> nodeQueue = new ArrayDeque<TreeNode>();
            nodeQueue.offer(root);
            boolean isOrderLeft = true;

            while (!nodeQueue.isEmpty()) {
                Deque<Integer> levelList = new LinkedList<Integer>();
                int size = nodeQueue.size();
                for (int i = 0; i < size; ++i) {
                    TreeNode curNode = nodeQueue.poll();
                    //本质是访问的节点如果是第二次就反转
                    if (isOrderLeft) {
                        assert curNode != null;
                        levelList.offerLast(curNode.val); //向左就尾插
                    } else {
                        assert curNode != null;
                        levelList.offerFirst(curNode.val); //向右就头插
                    }
                    //尾插，本质就是后续层序的操作
                    if (curNode.left != null) {
                        nodeQueue.offer(curNode.left);
                    }
                    if (curNode.right != null) {
                        nodeQueue.offer(curNode.right);
                    }
                }
                ans.add(new LinkedList<>(levelList));
                isOrderLeft = !isOrderLeft;
            }

            return ans;
        }
    }

}
