import java.util.Arrays;

public class PlusOne {

    /**
     * 用一个数组表示一个数字，每一个元素都表示这个数字每一位的数字，现在对这个数字进行+1操作
     * 问题在于需要解决仅为
     */
    static void main() {
        System.out.println(Arrays.toString(plusOne(new int[]{9,9})));
    }

    // 暴力解法，直接从后往前循环
    // 就是多一个布尔变量，有个解法是只要看到i不为9就直接返回的不需要布尔了，懒得写了，一个布尔说实话对空间占用没太大差别
    // 0ms beats 100% 43，21mb beats 79.03%
    public static int[] plusOne(int[] digits) {
        boolean addOne = false;
        for (int i = digits.length - 1; i >= 0 ; i--) {
            if(digits[i] == 9){
                digits[i] = 0;
                addOne = true;
            }else{
                digits[i] += 1;
                addOne = false;
            }
            if(!addOne) break;
        }
        if(addOne){
            int[] result = new int[digits.length + 1];
            result[0] = 1;
            System.arraycopy(digits, 0, result, 1, digits.length - 1);
            return result;
        }
        return digits;
    }

}