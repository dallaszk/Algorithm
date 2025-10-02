package unionfind;

public class UnionFind {
    private int[] parent;  // 父节点
    private int[] rank;    // 树的秩（近似高度）

    // 构造函数：初始化 n 个节点，每个节点的父亲是自己
    public UnionFind(int n) {
        parent = new int[n];
        rank = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
            rank[i] = 1;  // 初始秩为1
        }
    }

    // 查找根节点 + 路径压缩
    public int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]); // 路径压缩
        }
        return parent[x];
    }

    // 合并两个集合（按秩合并）
    public void union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);

        if (rootX == rootY) return;

        // 按秩合并：小树挂到大树下面
        if (rank[rootX] < rank[rootY]) {
            parent[rootX] = rootY;
        } else if (rank[rootX] > rank[rootY]) {
            parent[rootY] = rootX;
        } else {
            parent[rootY] = rootX;
            rank[rootX] += 1;
        }
    }

    // 判断是否在同一集合
    public boolean connected(int x, int y) {
        return find(x) == find(y);
    }

    // 测试
    public static void main(String[] args) {
        UnionFind uf = new UnionFind(10);

        uf.union(1, 2);
        uf.union(2, 3);
        uf.union(4, 5);

        System.out.println(uf.connected(1, 3)); // true
        System.out.println(uf.connected(1, 5)); // false

        uf.union(3, 5);
        System.out.println(uf.connected(1, 5)); // true
    }
}
