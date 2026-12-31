import java.util.*;

public class CourseSchedule {

    // 有一定数量的课程，每个课程以数字编号
    // 每个课程有个前置，前置一定要上完才能报这个课程（下面的prerequisites数组中第一个是当前课程，第二个是他的前置）
    // 问当前配置下是否有可能报所有课程
    static void main() {
        boolean dfs = false;
        System.out.println("numCourses = 2, prerequisites = [[1,0]], expected true, actual " + canFinish(2, new int[][]{{1, 0}}, dfs));
        System.out.println("numCourses = 2, prerequisites = [[1,0],[0,1]], expected false, actual " + canFinish(2, new int[][]{{1, 0}, {0, 1}}, dfs));
        System.out.println("numCourses = 4, prerequisites = [[0,1],[3,1],[1,3],[3,2]], expected false, actual " + canFinish(4, new int[][]{{0, 1}, {3, 1}, {1, 3}, {3, 2}}, dfs));
        System.out.println("numCourses = 5, prerequisites = [[1,4],[2,4],[3,1],[3,2]], expected true, actual " + canFinish(5, new int[][]{{1, 4}, {2, 4}, {3, 1}, {3, 2}}, dfs));
        System.out.println("numCourses = 8, prerequisites = [[1,0],[2,6],[1,7],[6,4],[7,0],[0,5]], expected true, actual " + canFinish(8, new int[][]{{1, 0}, {2, 6}, {1, 7}, {6, 4}, {7, 0}, {0, 5}}, dfs));
    }

    public static boolean canFinish(int numCourses, int[][] prerequisites, boolean dfs) {
        return dfs ? canFinishDFS(numCourses, prerequisites) : canFinishBFS(numCourses, prerequisites);
    }

    // DFS+三个状态判断是否存在环，整个前置可以看成一个图
    // 首先把prerequisites数组换成一个我们更好处理的数据结构
    // 然后对于每一个课程检测是否存在环，使用三个状态，0为未访问，1为正在检查，2为检查结束没有环（见下）
    // 7ms beats 69.37% 46.49mb beats 75.66%
    public static boolean canFinishDFS(int numCourses, int[][] prerequisites) {
        Map<Integer, List<Integer>> pre = new HashMap<>();
        for (int[] prerequisite : prerequisites) {
            pre.computeIfAbsent(prerequisite[0], (_) -> new ArrayList<>()).add(prerequisite[1]);
        }
        int[] status = new int[numCourses];
        for (int i = 0; i < numCourses; i++) {
            if (hasCycle(pre, status, i)) return false;
        }
        return true;
    }

    // 如果遇到正在检查的元素，一定存在环，直接返回true
    // 如果遇到已经检查完没有环，那就一定不存在环，直接返回false
    // 否则，把当前正在检查的节点设置为正在检查，然后对于他的每一个前置都检查前置是否存在环（递归）
    // 一旦发现某个前置存在环则直接返回true，而如果最终发现没有前置或者所有前置都不存在环就把这个节点设置成2并返回false表示不存在环
    public static boolean hasCycle(Map<Integer, List<Integer>> prerequisites, int[] status, int target) {
        if (status[target] == 1) return true;
        if (status[target] == 2) return false;

        status[target] = 1;
        for (int pre : prerequisites.getOrDefault(target, List.of())) {
            if (hasCycle(prerequisites, status, pre)) return true;
        }
        status[target] = 2;
        return false;
    }

    // BFS，原型应该是判断indegree，我觉得判断outdegree更自然一点
    // 一个无环图可以通过重复把入度为零的节点放入queue并删除这个节点指向其他节点的边来处理，而如果图中存在环则环内的节点入度永远不可能是零，因此无法被处理
    // 所以我们先把prerequisites换成一个好处理的数据结构，然后重复上述过程；每处理一个节点count++，最终所有能处理的处理完了之后如果还没有处理过所有节点则存在环
    // 9ms beats 21.82% 47.23mb beats 6.50%
    public static boolean canFinishBFS(int numCourses, int[][] prerequisites) {
        Map<Integer, List<Integer>> pre = new HashMap<>();
        int[] outdegree = new int[numCourses];
        for (int[] course : prerequisites) {
            pre.computeIfAbsent(course[0], (_) -> new ArrayList<>()).add(course[1]);
            outdegree[course[1]]++;
        }
        Deque<Integer> queue = new ArrayDeque<>();
        for (int course = 0; course < numCourses; course++) {
            if(outdegree[course] == 0) queue.offer(course);
        }
        int count = 0; // 有多少个入度为0的节点被读取
        while(!queue.isEmpty()){
            int current = queue.poll();
            count++;
            for (int p : pre.getOrDefault(current, List.of())){
                if(--outdegree[p] == 0) queue.offer(p);
            }
        }
        return count == numCourses;
    }

    // 检测环没做出来，dfs本身倒是简单，只是不能只用visited检测是否存在环
//    public static boolean canFinish(int numCourses, int[][] prerequisites) {
//        int[][] pre = new int[numCourses][numCourses - 1];
//        int[] len = new int[numCourses];
//        for (int[] prerequisite : prerequisites) {
//            pre[prerequisite[0]][len[prerequisite[0]]] = prerequisite[1];
//            len[prerequisite[0]]++;
//        }
//        Deque<Integer> stack = new ArrayDeque<>();
//        Map<Integer, List<Integer>> visited = new HashMap<>();
//        System.out.println(Arrays.deepToString(pre));
//        for (int course = 0; course < numCourses; course++) {
//            stack.push(course);
//            visited.clear();
//            while (!stack.isEmpty()) {
//                int current = stack.pop();
//                for (int i = 0; i < len[current]; i++) {
//                    stack.push(pre[current][i]);
//                    if (visited.containsKey(current) && visited.get(current).contains(pre[current][i])) return false;
//                    visited.computeIfAbsent(current, (k) -> new ArrayList<>()).add(pre[current][i]);
//                }
//            }
//        }
//        return true;
//    }

}
