import java.util.ArrayDeque;
import java.util.Deque;

public class SameTree {

    // 给两棵二叉树，判断两棵树是否相等
    static void main() {
        TreeNode p1 = new TreeNode(1, new TreeNode(2), new TreeNode(3));
        TreeNode q1 = new TreeNode(1, new TreeNode(2), new TreeNode(3));
        TreeNode p2 = new TreeNode(1, new TreeNode(2), null);
        TreeNode q2 = new TreeNode(1, null, new TreeNode(2));
        TreeNode p3 = new TreeNode(1, new TreeNode(2), new TreeNode(1));
        TreeNode q3 = new TreeNode(1, new TreeNode(1), new TreeNode(2));
        TreeNode p4 = new TreeNode(1);
        TreeNode q4 = new TreeNode(1, null, new TreeNode(2));
        System.out.println("1: expected true, actual: " + isSameTree(p1, q1));
        System.out.println("2: expected false(structure), actual: " + isSameTree(p2, q2));
        System.out.println("3: expected false(number), actual: " + isSameTree(p3, q3));
        System.out.println("4: expected false(structure), actual: " + isSameTree(p4, q4));
    }

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode() {
        }

        TreeNode(int val) {
            this.val = val;
        }

        TreeNode(int val, TreeNode left, TreeNode right) {
            this.val = val;
            this.left = left;
            this.right = right;
        }
    }

    // 递归解
    // 0ms beats 100% 42.5mb beats 15.26-93.92%
    public static boolean isSameTreeRecursion(TreeNode p, TreeNode q) {
        if (p == null && q == null) return true;
        if (p == null || q == null) return false;
        if (p.val != q.val) return false;
        return isSameTreeRecursion(p.left, q.left) && isSameTreeRecursion(p.right, q.right);
    }

    // 循环解
    // 双端队列两端维护两个栈，DeMorgan判断结构，判断数值就直接比较
    // 0ms beats 100% 42.7mb beats 15.26-71.31%
    public static boolean isSameTree(TreeNode p, TreeNode q) {
        if (p == null && q == null) return true;
        if (p == null || q == null) return false;
        // p3, p2, p1, q1, q2, q3
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.addFirst(p);
        stack.addLast(q);
        TreeNode currentP, currentQ;
        while (!stack.isEmpty()) {
            currentP = stack.removeFirst();
            currentQ = stack.removeLast();
            if (currentP.val != currentQ.val) return false;
            if (currentP.left != null || currentQ.left != null) {
                if (currentP.left == null || currentQ.left == null) return false;
                stack.addFirst(currentP.left);
                stack.addLast(currentQ.left);
            }
            if (currentP.right != null || currentQ.right != null) {
                if (currentP.right == null || currentQ.right == null) return false;
                stack.addFirst(currentP.right);
                stack.addLast(currentQ.right);
            }
        }
        return true;
    }
}