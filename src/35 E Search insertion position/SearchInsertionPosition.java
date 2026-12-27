public class SearchInsertionPosition {

    /**
     * 给定一个按升序排列的数组和一个目标值，如果目标值存在于数组中则返回其索引，不在就返回如果这个目标值插入这个数组之后应该在的索引和
     * 要求时间复杂度必须使0(log n)
     */
    static void main() {
        System.out.println(searchInsert(new int[]{1, 2}, 3));
    }

    // 不难想到是二分查找，主要是代码能力实在太差写不出来，你妈的，这次算作弊了
    // 0ms beats 100% 44.41mb beats 12-94%不等
    public static int searchInsert(int[] nums, int target) {
        int l = 0, h = Math.max(nums.length - 1, 0), m;
        while (l <= h) {
            m = (l + h) / 2;
            if (nums[m] == target) {
                return m;
            } else if (nums[m] < target) {
                l = m + 1;
            } else {
                h = m - 1;
            }
        }
        return l;
    }

}