package strs;

import java.util.List;

public class MaxDistance {
    public int maxDistance(List<List<Integer>> arrays) {
        int n = arrays.size();
        int res = 0;

        int globalMin = arrays.get(0).get(0);  //全局最小值
        int globalMax = arrays.get(0).get(arrays.get(0).size() - 1); //全局最大值

        //先比距离再更新，所以不会来自同一组
        for (int i = 1; i < n; i++) {
            int curMin = arrays.get(i).get(0);
            int curMax = arrays.get(i).get(arrays.get(i).size() - 1);

            // 和之前的数组比距离
            res = Math.max(res, Math.abs(curMax - globalMin));
            res = Math.max(res, Math.abs(globalMax - curMin));

            // 更新全局 min/max
            globalMin = Math.min(globalMin, curMin);
            globalMax = Math.max(globalMax, curMax);
        }
        return res;
    }
}
