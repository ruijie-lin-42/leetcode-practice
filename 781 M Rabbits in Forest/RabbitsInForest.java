import java.util.HashMap;

public class RabbitsInForest {

    // 森林中有一堆位置数量的兔子，每只兔子的颜色可能和其他某些相同，然后问了这些兔子中的一部分，说和这整片森林中你相同颜色的兔子有几只，并收集回答传递
    // 求森林中可能存在的兔子数量的最小值
    static void main() {
        System.out.println("answers=[1,1,2], expected: 5, actual: " + numRabbits(new int[]{1, 1, 2}));
        System.out.println("answers=[10,10,10], expected: 11, actual: " + numRabbits(new int[]{10, 10, 10}));
        System.out.println("answers=[1,0,1,0,0], expected: 5, actual: " + numRabbits(new int[]{1, 0, 1, 0, 0}));
    }

    // 根据每只兔子的回答把兔子分为不同的组，比如说回答1的就只能有另外一只兔子颜色和他相同，以此类推，如果出现两组1会被算法解决
    // 先遍历一遍回答，每只回答了的兔子一定在森林中因此计数加一
    // 每个回答视为一组，并在第一次预检这个回答的时候预期还有n只不同的兔子未回答或者还没问到
    // 若不是第一次遇到这个回答就在对应的组中减去一直到预期中未回答的兔子数为零
    // 最后遍历完了，则哈希表中剩下的就一定是未回答的兔子，直接统计累加即可
    // 理论上时间和空间应该都是O(n)，但是
    // 3ms beats 83.95% 44.13mb beats 38.44%
    public static int numRabbits(int[] answers) {
        HashMap<Integer, Integer> map = new HashMap<>(); // answer : expect unanswered
        int temp, num = 0;
        for (int answer : answers) {
            num++;
            if(answer == 0) continue;
            if (map.isEmpty() || !map.containsKey(answer)) map.put(answer, answer);
            else {
                temp = map.remove(answer);
                temp--;
                if (temp != 0) map.put(answer, temp);
            }
        }
        for (Integer integer : map.values()) {
            num += integer;
        }
        return num;
    }

}