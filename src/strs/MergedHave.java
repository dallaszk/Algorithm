package strs;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

//合并,交集
public class MergedHave {
    public int findMinArrowShots(int[][] points) {
        Arrays.sort(points, (o1, o2) -> o1[0] - o2[0]);

        LinkedList<int[]> merged = new LinkedList<>();

         for (int[] point : points) {
             if(merged.isEmpty() || point[0] > merged.getLast()[1]) {
                 merged.addLast(point);
             }else {
                 merged.getLast()[1] = Math.min(merged.getLast()[1], point[1]);

             }
         }
        return merged.size();
    }
}
