public class ContainerWithMostWater {

    // 给一个数组，把里面的每一个值视为一个矩形容器的两边的长度，现在往这个容器里装水，目标是找到能够装最多的水的容器的容量
    // 注意到这个容器能装多少水，取决于两个边里短的那一边，以及两个边之间的长度（说白了就是算这个矩形的面积）
    static void main() {
        System.out.println("[1,8,6,2,5,4,8,3,7], expected 49, actual: " + maxArea(new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7}));
        System.out.println("[1,1], expected 1, actual: " + maxArea(new int[]{1, 1}));
    }

    // 设置一个头尾指针，要求头指针一定在尾指针之前，分别指向容器的两个边，每次循环把当前两个边形成的容器的容积和当前记录的最大容积做比较，保留最大的那个
    // 每次比较完把两个边中更小的一方向内部收缩，尝试在内部寻找更长的边（因为每次往里缩，容器底的长度固定减一，因此必须要在内部找到更长的边才有可能使得容
    //  器更大，换句话说就是要在容器底的长度越大的情况下尝试找到更高的瓶颈
    // 5ms beats 82.80% 77.3mb beats 29.41-93.55%不等
    public static int maxArea(int[] height) {
        int max = 0, first = 0, second = height.length - 1;
        while (first < second) {
            max = Math.max(max, (second - first) * Math.min(height[first], height[second]));
            if (height[first] < height[second]) first++;
            else second--;
        }
        return max;
    }

}