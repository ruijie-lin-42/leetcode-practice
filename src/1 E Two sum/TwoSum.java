import java.util.*;

public class TwoSum {

    // 给定一个nums数组和一个target，返回数组中相加等于target的两个数的索引
    static void main(String[] args) {
        System.out.println(Arrays.toString(twoSum(new int[]{3,3}, 6)));
    }

    // 哈希表，遍历nums，每一个元素如果不存在就加入表中，然后查表如果存在对应的元素就拿索引
    // 2ms beats 99.37%, 47.16mb beats 39.63%
    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            map.putIfAbsent(nums[i], i);
            int second = target - nums[i];
            if(map.containsKey(second) && map.get(second) != i) return new int[]{map.get(second), i};
        }
        return new int[]{};
    }

    // 暴力解法
    // 45ms beats 24.83% 46.73mb beats 89.45%
    public static int[] twoSumBrute(int[] nums, int target){
        for (int i = 0; i < nums.length; i++) {
            for (int j = i+1; j < nums.length; j++) {
                if(nums[i] + nums[j] == target){
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{};
    }

}
