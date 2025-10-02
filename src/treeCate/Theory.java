package treeCate;

import java.util.*;

public class Theory {

}

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode() {
    }

    TreeNode(int val) {
        this.val = val;
    }

    TreeNode(int val, TreeNode left, TreeNode right) {
        this.val = val;
        this.left = left;
        this.right = right;
    }
}

// 深度优先搜索（DFS）(递归)
class DFSRecursive {
    // 前序遍历（根-左-右）
    public static void preorder(TreeNode root) {
        if (root == null) return;
        System.out.print(root.val + " ");
        preorder(root.left);
        preorder(root.right);
    }

    // 中序遍历（左-根-右）
    public static void inorder(TreeNode root) {
        if (root == null) return;
        inorder(root.left);
        System.out.print(root.val + " ");
        inorder(root.right);
    }

    // 后序遍历（左-右-根）
    public static void postorder(TreeNode root) {
        if (root == null) return;
        postorder(root.left);
        postorder(root.right);
        System.out.print(root.val + " ");
    }

}


// 深度优先搜索（DFS）(非递归)
class DFSIterative {
    // 前序遍历（根-左-右）
    public static void preorder(TreeNode root) {
        if (root == null) return;
        Stack<TreeNode> stack = new Stack<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            TreeNode node = stack.pop();
            System.out.print(node.val + " ");
            if (node.right != null) stack.push(node.right);
            if (node.left != null) stack.push(node.left);
        }
    }

    // 中序遍历（左-根-右）
    public static void inorder(TreeNode root) {
        Stack<TreeNode> stack = new Stack<>();
        TreeNode curr = root;
        while (curr != null || !stack.isEmpty()) {
            while (curr != null) { // 先压左子树
                stack.push(curr);
                curr = curr.left;
            }
            curr = stack.pop();
            System.out.print(curr.val + " ");
            curr = curr.right; // 访问右子树
        }
    }

    // 后序遍历（左-右-根）
    public static void postorder(TreeNode root) {
        if (root == null) return;
        Stack<TreeNode> stack1 = new Stack<>();
        Stack<TreeNode> stack2 = new Stack<>();
        stack1.push(root);
        while (!stack1.isEmpty()) {
            TreeNode node = stack1.pop();
            stack2.push(node);
            if (node.left != null) stack1.push(node.left);
            if (node.right != null) stack1.push(node.right);
        }
        while (!stack2.isEmpty()) {
            System.out.print(stack2.pop().val + " ");
        }
    }
}

// 层序遍历
class BFSIterative {
    // 层序遍历（非递归）
    public static void levelOrder(TreeNode root) {
        if (root == null) return;
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            System.out.print(node.val + " ");
            if (node.left != null) queue.offer(node.left);
            if (node.right != null) queue.offer(node.right);
        }
    }
}

// 层序遍历，带层数
class LevelOrderByBatch {
    public static void levelOrder(TreeNode root) {
        if (root == null) return;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        int level = 0;

        while (!queue.isEmpty()) {
            int size = queue.size(); // 当前层的节点数
            level++;
            System.out.print("层 " + level + ": ");

            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                System.out.print(node.val + " ");
                if (node.left != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }
            System.out.println();
        }
    }
}

// 层序遍历递归
class LevelOrderRecursive {
    List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        if (root == null) {
            return ans;
        }
        levelOrderHelper(root, ans, 1);
        return ans;
    }

    void levelOrderHelper(TreeNode root, List<List<Integer>> ans, int level) {
        if (root == null) {
            return;
        }
        List<Integer> tempAns = new ArrayList<>(); // 每一层新建一个list
        if (ans.size() < level) { // ans的size小于当前层数，说明是新的一层
            ans.add(tempAns);
        }
        ans.get(level - 1).add(root.val); // level从1开始，list的index从0开始
        levelOrderHelper(root.left, ans, level + 1); // 访问左子树
        levelOrderHelper(root.right, ans, level + 1); // 访问右子树
    }
}


