import java.util.Arrays;

public class ApplyOperationsToMakeAllArrayElementsZero {

    public static void main(String[] args) {
        System.out.println("nums = [2,2,3,1,1,0], k = 3, expected true, actual " + checkArray(new int[]{2, 2, 3, 1, 1, 0}, 3));
        System.out.println("nums = [1,3,1,1], k = 2, expected false, actual " + checkArray(new int[]{1, 3, 1, 1}, 2));
        System.out.println("nums = [0, 72], k = 2, expected false, actual " + checkArray(new int[]{0, 71}, 2));
    }

    public static boolean checkArray(int[] nums, int k) {
        int current = 0;
        for (int i = 0; i < nums.length; i++) {
            if(current > nums[i]) return false;
            nums[i] -= current;
            current += nums[i];
            if(i >= k - 1) current -= nums[i - k + 1];
        }
        return current == 0;
    }

}
