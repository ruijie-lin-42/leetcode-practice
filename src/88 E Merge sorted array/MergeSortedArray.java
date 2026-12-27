import java.util.Arrays;

public class MergeSortedArray {

    static void main() {
        int[] nums1 = new int[]{-1, 0, 0, 3, 3, 3, 0, 0, 0};
        int[] nums2 = new int[]{1, 2, 2};
        merge(nums1, 6, nums2, 3);
        System.out.println(Arrays.toString(nums1));
    }

    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        if (nums1.length == 0 || nums2.length == 0) return;
        int j = 0;
        for (int i = 0; i < m + n; i++) {
            if (i < m) continue;
            System.out.println(i + " " + j + " " + (m + n));
            nums1[i] = nums2[j++];
        }
        Arrays.sort(nums1);
    }

}
