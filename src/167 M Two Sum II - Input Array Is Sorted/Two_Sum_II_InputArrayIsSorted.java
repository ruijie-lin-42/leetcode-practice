import java.util.Arrays;

public class Two_Sum_II_InputArrayIsSorted {

    // 给一个数组，其按升序排序，保证一定有两个数使其相加等于给出的target，找到这两个数
    // 不过注意要求以1为索引起点，比如说正常索引是0，1，2...，这里是1，2，3...，不过不难返回的时候加上1即可
    static void main() {
        System.out.println("numbers=[2,7,11,15], target=9, expected: [1,2], actual: " + Arrays.toString(twoSum(new int[]{2, 7, 11, 15}, 9)));
        System.out.println("numbers=[2,7,11,15], target=9, expected: [1,3], actual: " + Arrays.toString(twoSum(new int[]{2, 3, 4}, 6)));
        System.out.println("numbers=[2,7,11,15], target=9, expected: [1,2], actual: " + Arrays.toString(twoSum(new int[]{-1, 0}, -1)));
    }

    // 没啥好说的了，左边右边两个指针，指向的值相加，等于就返回，小于target就说明数值笑了需要加左边的，大于target就减右边的
    // 2ms beats 96.68% 48.26 beats 79.95%
    public static int[] twoSum(int[] numbers, int target) {
        int left = 0, right = numbers.length - 1;
        while (left != right) {
            if (numbers[left] + numbers[right] == target)
                return new int[]{left + 1, right + 1};
            else if (numbers[left] + numbers[right] < target)
                left++;
            else
                right--;
        }
        return new int[]{};
    }

}
