package treeCate;

//将二叉排序树转换为双向链表

public class TreeToDList {

    Node head, pre;

    public Node treeToDoublyList(Node root) {
        if(root == null) return null;
        dfs(root);
        head.left = pre;
        pre.right = head;//进行头节点和尾节点的相互指向，这两句的顺序也是可以颠倒的

        return head;

    }

    public void dfs(Node cur){
        if(cur==null) return;
        dfs(cur.left);

        //pre用于记录双向链表中位于cur左侧的节点，即上一次迭代中的cur,当pre==null时，cur左侧没有节点,即此时cur为双向链表中的头节点
        if (pre == null) {
            head = cur;
        } else {
            //反之，pre!=null时，cur左侧存在节点pre，需要进行pre.right=cur的操作。
            pre.right = cur;
        }
        cur.left = pre;//pre是否为null对这句没有影响,且这句放在上面两句if else之前也是可以的。
        pre = cur;//pre指向当前的cur
        dfs(cur.right);//全部迭代完成后，pre指向双向链表中的尾节点
    }

    public static void main(String[] args) {
        //root=[4,2,5,1,3]
        Node root = new Node(4);
        Node left = new Node(2);
        Node right = new Node(5);
        Node leftLeft = new Node(1);
        Node leftRight = new Node(3);
        root.left = left;
        root.right = right;
        left.left = leftLeft;
        left.right = leftRight;
        TreeToDList treeToDList = new TreeToDList();
        Node result = treeToDList.treeToDoublyList(root);
    }
}
