public class TaskScheduler {

    // CPU有若干个任务，每个任务之间至少隔n个位置，每个位置上要么有要么没有任务执行，求执行给出任务需要花费的最小的时间
    static void main() {
        System.out.println("tasks = [\"A\",\"A\",\"A\",\"B\",\"B\",\"B\"], n = 2, expected 8, actual " + leastInterval(new char[]{'A', 'A', 'A', 'B', 'B', 'B'}, 2));
        System.out.println("tasks = [\"A\",\"C\",\"A\",\"B\",\"D\",\"B\"], n = 1, expected 6, actual " + leastInterval(new char[]{'A', 'C', 'A', 'B', 'D', 'B'}, 1));
        System.out.println("tasks = [\"A\",\"A\",\"A\",\"B\",\"B\",\"B\"], n = 3, expected 10, actual " + leastInterval(new char[]{'A', 'A', 'A', 'B', 'B', 'B'}, 3));
    }

    // 只关心数量最多的任务，这些任务之间必需隔n个interval，因此每一块是n+1长度，然后这些块一共有max-1个，因此除了最后一块不需要空位的就是(max-1)(n+1)，最后加上不需要空位的
    // 如果没有空位就直接是tasks列表长度了
    // 3ms 47mb
    public static int leastInterval(char[] tasks, int n) {
        int[] freq = new int[26];
        int max = 0, count = 0;
        for (int i = 0; i < tasks.length; i++) {
            if (++freq[tasks[i] - 'A'] > max) {
                max = freq[tasks[i] - 'A'];
                count = 1;
            } else if (freq[tasks[i] - 'A'] == max) {
                count++;
            }
        }
        return Math.max(tasks.length, (max - 1) * (n + 1) + count);
    }

}