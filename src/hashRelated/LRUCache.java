package hashRelated;

import java.util.HashMap;
import java.util.Map;

public class LRUCache {
    // 这里可以使用双向链表和哈希表来实现 LRU 缓存
    // 双向链表用于维护访问顺序，哈希表用于快速查找缓存中的元素

    // 具体实现代码可以根据需要进行编写

    // 例如，可以定义一个节点类 Node，包含 key、value、prev 和 next 指针
    // 然后定义 LRUCache 类，包含容量、哈希表、头尾指针等属性

    // 还需要实现 get 和 put 方法来处理缓存的访问和更新逻辑

    public class DLinkedNode { // 双向链表的节点类
        int key;
        int value;
        DLinkedNode prev;
        DLinkedNode next;
        DLinkedNode(){}
        DLinkedNode(int key, int value){
            this.key=key;
            this.value=value;
        }
    }

    private Map<Integer,DLinkedNode> cache = new HashMap<>(); // 哈希表，用于存储 key 和对应的双向链表节点

    private int capacity;

    private int size;

    private DLinkedNode head, tail;


    public LRUCache(int capacity) {
        this.size = 0;
        this.capacity=capacity;

        head = new DLinkedNode();
        tail = new DLinkedNode();

        head.next = tail;
        tail.prev = head;

    }

    public int get(int key) {
        DLinkedNode node = cache.get(key);
        if(node==null){
            return -1;
        }

        moveToHead(node); // 将访问的节点移动到头部，表示最近使用过
        return node.value;

    }

    public void put(int key, int value) {
        DLinkedNode node = cache.get(key);
        if(node==null){ // 如果 key 不存在，则创建一个新的节点
            DLinkedNode newNode = new DLinkedNode(key,value);
            cache.put(key, newNode);
            addToHead(newNode);
            size++;
            if(size>capacity){
                DLinkedNode tail = removeTail(); // 移除尾部节点，表示最久未使用的节点
                cache.remove(tail.key); //cache 中也要移除对应的 key
                size--;
            }
        }else{ // 如果 key 已经存在，则更新节点的值并将其移动到头部
            node.value=value;
            moveToHead(node);
        }

    }

    private void addToHead(DLinkedNode node){
        node.next=head.next;
        head.next.prev=node;
        head.next = node;
        node.prev=head;
    }

    private void removeNode(DLinkedNode node){
        node.next.prev=node.prev;
        node.prev.next=node.next;
    }

    private void moveToHead(DLinkedNode node){
        removeNode(node);
        addToHead(node);
    }

    private DLinkedNode removeTail(){
        DLinkedNode res = tail.prev;
        removeNode(res);
        return res;
    }
}
