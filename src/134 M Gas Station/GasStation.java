public class GasStation {

    // 想象一个环形公路，公路上分布着多个加油站，第i个加油站可以加gas[i]，从第i个加油站触发前往下一个加油站需要耗费cost[i]的汽油
    // 问 是否可以从任意一个加油站开始，一直往前开，最后重新回到起始的这个加油站？可以的话返回起始加油站的索引，不行就返回-1
    static void main() {
        System.out.println("gas[1,2,3,4,5], cost[3,4,5,1,2], expected: 3, actual: " +
                canCompleteCircuit(new int[]{1, 2, 3, 4, 5}, new int[]{3, 4, 5, 1, 2}));
        System.out.println("gas[2,3,4], cost[3,4,3], expected: -1, actual: " +
                canCompleteCircuit(new int[]{2, 3, 4}, new int[]{3, 4, 3}));
        System.out.println("gas[0,0,0,2], cost[0,0,1,0], expected: 3, actual: " +
                canCompleteCircuit(new int[]{0, 0, 0, 2}, new int[]{0, 0, 1, 0}));
    }

    // 如果从start能直接一直往前走到start畅通无阻则无所谓，如果中间遇到了某个障碍无法跨国则把start设为当前位置的下一位重新开始计算
    // 无解只会出现在所有加油站能加的总油量小于转一圈所需的油耗量，而如果有解则一定唯一
    // 因此在最后遍历完成之后同意判断是否存在解（根据total）
    // 可以想象成如果到某一个加油站加油之后无法到达下一个加油站，那么由于从start能够到达当前节点i，因此当前节点之前的所有节点都是对油量有贡献的，只有
    //  当前节点i会导致油耗大于加的油总量，而我们一开始是从索引0开始的，因此可以直接往后寻找且无需循环多次（直接循环一次即可）
    // 遇到无法通过的节点的时候往后重新开始寻找的意思就是需要在当前无法通过的节点之后找仍然能做贡献的节点，只要算到最后发现总油量小于总油耗就一定无法绕圈
    //  而如果能够绕圈则一定存在一个节点使其开始到最后都一定不会遇到无法通过的节点（从该节点到最后都是有贡献的），否则也无解，即总油量一定小于总油耗
    // 2ms beats 99.25% 119.32mb beats 65.27%
    public static int canCompleteCircuit(int[] gas, int[] cost) {
        int tank = 0, start = 0, total = 0;
        for (int i = 0; i < gas.length; i++) {
            tank += gas[i] - cost[i];
            total += gas[i] - cost[i];
            if (tank < 0) {
                tank = 0;
                start = i + 1;
            }
        }
        return total >= 0 ? start : -1;
    }

}
