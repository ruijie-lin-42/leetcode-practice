import java.util.*;

public class FindEventualSafeStates {

    // 给一个图，其中每个子数组都表示当前节点（i）指向的节点，要求按升序返回所有最终指向某个没有任何出边的节点的节点
    static void main() {
        boolean dfs = false;
        System.out.println("graph = [[1,2],[2,3],[5],[0],[5],[],[]], expected [2,4,5,6], actual " + eventualSafeNodes(new int[][]{{1, 2}, {2, 3}, {5}, {0}, {5}, {}, {}}, dfs));
        System.out.println("graph = [[1,2,3,4],[1,2],[3,4],[0,4],[]], expected [4], actual " + eventualSafeNodes(new int[][]{{1, 2, 3, 4}, {1, 2}, {3, 4}, {0, 4}, {}}, dfs));
    }

    public static List<Integer> eventualSafeNodes(int[][] graph, boolean dfs) {
        return dfs ? eventualSafeNodesDFS(graph) : eventualSafeNodesBFS(graph);
    }

    // DFS+三色判环，参考207
    // 状态=0为未检查，1为正在检查（如果再次遇到状态为1的则该节点一定在环中），2为检查过确认无环
    // 25ms beats 36.44% 67.12 beats 5.66%
    public static List<Integer> eventualSafeNodesDFS(int[][] graph) {
        Map<Integer, List<Integer>> g = new HashMap<>();
        for (int node = 0; node < graph.length; node++) {
            for (int pointTo = 0; pointTo < graph[node].length; pointTo++) {
                g.computeIfAbsent(node, (_) -> new ArrayList<>()).add(graph[node][pointTo]);
            }
        }
        int[] status = new int[graph.length];
        List<Integer> res = new LinkedList<>();
        for (int node = 0; node < graph.length; node++) {
            if (!hasCycle(g, status, node)) res.addLast(node);
        }
        return res;
    }

    public static boolean hasCycle(Map<Integer, List<Integer>> graph, int[] status, int target) {
        if (status[target] == 1) return true;
        if (status[target] == 2) return false;

        status[target] = 1;
        for (int next : graph.getOrDefault(target, List.of())) {
            if (hasCycle(graph, status, next)) return true;
        }
        status[target] = 2;
        return false;
    }

    // BFS+入度判环，参考207，只不过207用的是出度，这里写入度
    // 28ms beats 23.50% 65.30mb beats 5.66%
    public static List<Integer> eventualSafeNodesBFS(int[][] graph) {
        Map<Integer, List<Integer>> g = new HashMap<>();
        int[] outdegree = new int[graph.length];
        for (int node = 0; node < graph.length; node++) {
            for (int pointTo = 0; pointTo < graph[node].length; pointTo++) {
                g.computeIfAbsent(graph[node][pointTo], (_) -> new ArrayList<>()).add(node);
                outdegree[node]++;
            }
        }
        Deque<Integer> queue = new ArrayDeque<>();
        for (int node = 0; node < outdegree.length; node++) {
            if(outdegree[node] == 0) queue.offer(node);
        }
        while(!queue.isEmpty()){
            int node = queue.poll();
            for (int next : g.getOrDefault(node, List.of())){
                if(--outdegree[next] == 0) queue.offer(next);
            }
        }
        List<Integer> res = new ArrayList<>();
        for (int node = 0; node < outdegree.length; node++) {
            if(outdegree[node] == 0) res.add(node);
        }
        return res;
    }


}
