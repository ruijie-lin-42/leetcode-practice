public class FindTheDuplicateNumber {

    // 给一个长度为n+1的数组，其中包含的数值一定在范围[1,n]内，且有一个数值至少重复一次，找出重复的数值
    static void main() {
        System.out.println("[1,3,4,2,2], expected 2, actual: " + findDuplicate(new int[]{1, 3, 4, 2, 2}));
        System.out.println("[3,1,3,4,2], expected 3, actual: " + findDuplicate(new int[]{3, 1, 3, 4, 2}));
        System.out.println("[3,3,3,3,3], expected 3, actual: " + findDuplicate(new int[]{3, 3, 3, 3, 3}));
    }

    // 首先明确一点，该数组一定存在一个环
    // 快慢指针判圈法，由于nums里的数值一定在范围1到n中，因此把这个数组本身看作一个链表，每一个数值看作对链表下一个节点的引用（也就是当成数组的索引）
    // 和链表找环一样（详见141-142），重复的索引就相当于是重复的指针，也就是说有两个节点的next同时指向一个节点，因此环的起始位置就是重复的元素
    // 4ms beats 91.96% 83mb beats 39.64-80.96%
    public static int findDuplicate(int[] nums) {
        int s = 0, f = 0, t = 0;
        do {
            s = nums[s];
            f = nums[nums[f]];
        } while (s != f);
        while(t != s){
            t = nums[t];
            s = nums[s];
        }
        return s;
    }
}