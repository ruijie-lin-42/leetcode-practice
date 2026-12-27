public class CanPlaceFlowers {

    // 给一个数组，其中只包含0和1，将其视为一个flowerbed，然后每一个数字都是一个坑，每个坑能种一朵花，如果坑内已有花就是1，没有就是0
    // 要求花不能紧挨着种，也就是如果一个坑是1那么1的前后都必须是0
    // 给一个n，问在当前已经种下的花的位置不发生改变的话是否可以再往这个flowerbed种种植n朵花
    static void main() {
        System.out.println("flowerbed=[1,0,0,0,1], n=1, expected: true, actual: " + canPlaceFlowers(new int[]{1, 0, 0, 0, 1}, 1));
        System.out.println("flowerbed=[1,0,0,0,1], n=2, expected: false, actual: " + canPlaceFlowers(new int[]{1, 0, 0, 0, 1}, 2));
        System.out.println("flowerbed=[0,1,0], n=1, expected: false, actual: " + canPlaceFlowers(new int[]{0, 1, 0}, 1));
        System.out.println("flowerbed=[1,0,0,0,0,1], n=2, expected: false, actual: " + canPlaceFlowers(new int[]{1, 0, 0, 0, 0, 1}, 2));
        System.out.println("flowerbed=[1,0,0,0,1,0,0], n=2, expected: true, actual: " + canPlaceFlowers(new int[]{1, 0, 0, 0, 1, 0, 0}, 2));
        System.out.println("flowerbed=[0,0,1,0,0], n=1, expected: true, actual: " + canPlaceFlowers(new int[]{0, 0, 1, 0, 0}, 1));
    }

    // 直接遍历一遍，如果当前是1那么就说明1的下一位一定是0，但是当前和下一位都无法种花因此直接跳到再下一位判断（多一个i++）
    // 如果当前是0就说明可能可以种花，此时判断下一位是否为0，是的话就可以种，并由于下一位一定种不了因此直接再跳到下一位（多一个i++）
    // 不需要判断前面，因为上述两种情况都保证每一次循环当前位置的前面不会有1
    // 但是注意需要判断是否到达数组末尾，数组末尾如果不是1那么一定能种一朵花，且无需判断下一位，判断就数组越界了（直接用短路）
    // 1ms beats 98.61% 47.97mb beats 19.02%
    public static boolean canPlaceFlowers(int[] flowerbed, int n) {
        int placed = 0;
        for (int i = 0; i < flowerbed.length && placed < n; i++) {
            if (flowerbed[i] == 0) {
                if (i == flowerbed.length - 1 || flowerbed[i + 1] == 0) {
                    flowerbed[i] = 1;
                    placed++;
                    i++;
                }
            } else {
                i++;
            }
        }
        return placed == n;
    }

    // 不能移动已有的花盆，如果可以就是这个解法
//    public static boolean canPlaceFlowers(int[] flowerbed, int n) {
//        int size = flowerbed.length;
//        int largest = size % 2 == 0 ? size / 2 : size / 2 + 1;
//        int flowers = 0;
//        for (int flower : flowerbed) {
//            flowers += flower;
//        }
//        return flowers + n <= largest;
//    }

}