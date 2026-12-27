public class FindPivotIndex {

    // 给一个数组，找出最左侧的pivot，定义为pivot左边的数字之和严格等于右边的数字之和
    static void main() {
        System.out.println("nums = [1,7,3,6,5,6], expected 3, actual " + pivotIndex(new int[]{1, 7, 3, 6, 5, 6}));
        System.out.println("nums = [1,2,3], expected -1, actual " + pivotIndex(new int[]{1, 2, 3}));
        System.out.println("nums = [2,1,-1], expected 0, actual " + pivotIndex(new int[]{2, 1, -1}));
    }

    // 前缀和，O(n)时间和空间，先遍历一遍nums求出和和每个位置上的前缀和，再遍历一遍前缀和，如果所有数字之和减去前缀和减去当前数字等于前缀和那么就是pivot
    // 1ms 46mb
    public static int pivotIndex(int[] nums) {
        int[] prefix = new int[nums.length];
        int sum = 0;
        for (int i = 0; i < nums.length; i++) {
            prefix[i] = sum;
            sum += nums[i];
        }
        for (int i = 0; i < prefix.length; i++) {
            if(sum - prefix[i] - nums[i] == prefix[i]) return i;
        }
        return -1;
    }

}
