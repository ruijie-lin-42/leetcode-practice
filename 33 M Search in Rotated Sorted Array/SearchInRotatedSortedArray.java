public class SearchInRotatedSortedArray {

    // 首先有一个长度为n的数组，其中每一个元素都是独立的且按升序排列，现在在一个未知索引k处把这个数组划成两半，左旋（其实就是交换）这两半的位置
    // 换句话说就是变成{k, k+1, ... , n-1, 0, 1, ... , k-1}
    // 然后给一个target，要求在O(log n)的时间内找到这个target
    static void main() {
        System.out.println("nums={4,5,6,7,0,1,2}, target=0, expected: 4, actual: " + search(new int[]{4, 5, 6, 7, 0, 1, 2}, 0));
        System.out.println("nums={4,5,6,7,0,1,2}, target=3, expected: -1, actual: " + search(new int[]{4, 5, 6, 7, 0, 1, 2}, 3));
        System.out.println("nums={1}, target=0, expected: -1, actual: " + search(new int[]{1}, 0));
        System.out.println("nums={1}, target=1, expected: 0, actual: " + search(new int[]{1}, 1));
        System.out.println("nums={4,5,6,7,8,1,2,3}, target=8, expected: 4, actual: " + search(new int[]{4, 5, 6, 7, 8, 1, 2, 3}, 8));
        System.out.println("nums={3,1}, target=1, expected: 1, actual: " + search(new int[]{3, 1}, 1));
    }

    // 其实没啥思路，只是改了一下传统二分搜索的low和high变换的条件
    // 因为找到mid之后target要么等于mid要么小于要么大于，target一定在这三个区间上，然后就是判断target到底在哪个区间
    // 等于mid不说了，在mid左边的区间的时候要么是小于mid大于low（左边没有截断），要么是小于mid小于low（左边有截断，没有截断就在右区间），小于mid小于low内再判断截断
    // 在mid右区间也是类似的道理
    // 判断截断就是看low或者high和mid的比值大小，以左区间为例，如果low小于mid那么说明一定没有截断（由于旋转前的数组严格升序），反之一定有截断，右区间同理
    // 0ms beats 100% 43.90mb beats 28.10%
    static public int search(int[] nums, int target) {
        int low = 0, high = nums.length - 1, mid = low + (high - low) / 2;
        while (low <= high) {
            if (target == nums[mid]) return mid;
            else if (target < nums[mid]) {
                if (target == nums[low]) return low;
                else if (target < nums[low]) {
                    if (nums[low] <= nums[mid]) {
                        low = mid + 1;
                    } else {
                        high = mid - 1;
                    }
                } else {
                    high = mid - 1;
                }
            } else {
                if (target == nums[high]) return high;
                else if (target >= nums[high]) {
                    if (nums[high] > nums[mid]) {
                        high = mid - 1;
                    } else {
                        low = mid + 1;
                    }
                } else {
                    low = mid + 1;
                }
            }
            mid = low + (high - low) / 2;
        }
        return -1;
    }

}