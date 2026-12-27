public class MaxConsecutiveOnesIII {

    // 数组里有一堆0和1，最多能够把k个0翻转成1，找出翻转0之后最长的连续1子字符串的长度
    static void main() {
        System.out.println("nums = [1,1,1,0,0,0,1,1,1,1,0] k = 2, expected 6, actual " + longestOnes(new int[]{1,1,1,0,0,0,1,1,1,1,0}, 2));
        System.out.println("nums = [0,0,1,1,0,0,1,1,1,0,1,1,0,0,0,1,1,1,1] k = 3, expected 10, actual " + longestOnes(new int[]{0,0,1,1,0,0,1,1,1,0,1,1,0,0,0,1,1,1,1}, 3));
        System.out.println("nums = [0,0,0,1] k = 4, expected 4, actual " + longestOnes(new int[]{0,0,0,1}, 4));
    }

    // 滑动窗口，右指针往前走，左指针指向当前子串的第一个1
    // 右指针遇到0如果还有0可以翻转就先翻转，没有了就移动左指针至其右边第一个0，翻转这个1变成0（实际上并没有翻转），sema++，然后右指针此时是0因此sema--，所以sema不变
    // 每次移动左指针找最大，最后返回再找一次最大
    // 3ms 54mb
    public static int longestOnes(int[] nums, int k) {
        int left = 0, right = 0, sema = k, max = 0;
        for (; right < nums.length; right++) {
            if(nums[right] == 0){
                if(sema > 0) sema--;
                else{
                    max = Math.max(right - left, max);
                    while(nums[left] != 0){
                        left++;
                    }
                    left++;
                }
            }
        }
        return Math.max(right - left, max);
    }

}