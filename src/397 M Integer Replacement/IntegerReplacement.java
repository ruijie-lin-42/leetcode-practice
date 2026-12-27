public class IntegerReplacement {

    // 给一个int整数n，对其进行如下操作：如果是偶数就除以2，是奇数就选择+1或者-1，求出其变成1的最小步数
    static void main() {
        System.out.println("n=8, expected: 3, actual: " + integerReplacement(8));
        System.out.println("n=7, expected: 4, actual: " + integerReplacement(7));
        System.out.println("n=4, expected: 2, actual: " + integerReplacement(4));
        System.out.println("n=3, expected: 2, actual: " + integerReplacement(3));
        System.out.println("n=" + Integer.MAX_VALUE + ", expected: 1, actual: " + integerReplacement(Integer.MAX_VALUE));
    }

    // 我们希望让这个数尽可能多的除以2，因为除以2向1移动的距离一定大于等于+1或者-1
    // 如果当前是偶数，那就直接除以2；如果是奇数，就根据+1或者-1分类讨论
    // 优先选择+1或者-1之后除以2能得到一个偶数的情况，因为不可能两者都是奇数（2x=n-1，2(x+2)=2x+4=n+1，无解）
    // 优先选择-1之后除以2能直接得到1的情况（也就是3），因为+1之后除以2无法得到1，除非这个数本身已经是1了（(x+1)/2=1）
    // 除开以上优先选择的情况，那么最后只剩下+1之后除以2为偶数的情况了，那就+1
    // 0ms beats 100% 42.06mb beats 61.75%
    public static int integerReplacement(int n) {
        if (n == Integer.MAX_VALUE) return 32; // Integer.MAX_VALUE + 1 就是2 ^ 31， 一直除以2就是31次得到2，再除以2就是32次得到1
        int steps = 0, current = n, caseMinOne;
        while (current > 1) {
            steps++;
            if (current % 2 == 0) current /= 2;
            else {
                caseMinOne = (current - 1) / 2;
                if (caseMinOne == 1 || caseMinOne % 2 == 0) current -= 1;
                else current += 1;
            }
        }
        return steps;
    }

}