import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ContiguousArray {

    // 给一个01数组，找出最长子数组，其中子数组里0和1的数量相同
    static void main() {
        System.out.println("nums = [0,1], expected 2, actual " + findMaxLength(new int[]{0, 1}));
        System.out.println("nums = [0,1,0], expected 2, actual " + findMaxLength(new int[]{0, 1, 0}));
        System.out.println("nums = [0,1,1,1,1,1,0,0,0], expected 6, actual " + findMaxLength(new int[]{0, 1, 1, 1, 1, 1, 0, 0, 0}));
        System.out.println("nums = [0,1,0,1], expected 4, actual " + findMaxLength(new int[]{0, 1, 0, 1}));
    }

    // 前缀和，遍历的时候遇到0的话sum--，否则sum++
    // 如果当前前缀和没有遇到过就加入map，遇到过就说明当前索引与之前遇到该前缀和的所以区间内的子数组包含相同数量的0和1
    // 然后再加一个检查是否当前前缀和也等于0，如果等于0那么一定比任何上述得到的子数组长
    // 24ms 64mb
    public static int findMaxLength(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        int sum = 0, max = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i] == 0 ? -1 : 1;
            if(map.containsKey(sum)) max = Math.max(max, i - map.get(sum));
            else map.put(sum, i);
            if(sum == 0) max = Math.max(i + 1, max);
        }
        return max;
    }

}