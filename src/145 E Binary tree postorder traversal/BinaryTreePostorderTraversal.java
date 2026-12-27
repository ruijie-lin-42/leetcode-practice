import java.util.*;

public class BinaryTreePostorderTraversal {

    // 给一个树，进行postordertraversal
    static void main() {
        TreeNode root = new TreeNode(1, new TreeNode(2, new TreeNode(4), new TreeNode(5, new TreeNode(6), new TreeNode(7))), new TreeNode(3, null, new TreeNode(8, new TreeNode(9), null)));
        System.out.println("循环版本：" + postorderTraversal(root));
        System.out.println("递归版本：" + postorderTraversalRecursion(root));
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

    // 递归解，没啥好说的
    // 0ms beats 100% 43.52mb beats 15.42%
    private static List<Integer> postorderTraversalRecursion(TreeNode root) {
        if (root == null) return new ArrayList<>();
        List<Integer> result = new ArrayList<>();
        result.addAll(postorderTraversalRecursion(root.left));
        result.addAll(postorderTraversalRecursion(root.right));
        result.add(root.val);
        return result;
    }

    // 循环解，用了两个栈，主要是观察到preorder的顺序是根-左-右，postorder是左-右-根，发现postorder刚好适合preorder的左右交换之后翻过来，
    //  因此相比preorder的单栈需要另外开一个栈，先预检一遍整个树把所有节点按postorder的顺序加入第二个栈，检查完了再一次性全部把第二个栈的元素pop出来
    // 0ms beats 100% 43.29mb beats 33.57%
    private static List<Integer> postorderTraversal(TreeNode root) {
        if (root == null) return new ArrayList<>();
        List<Integer> result = new ArrayList<>();
        Deque<TreeNode> preCheckStack = new ArrayDeque<>();
        Deque<TreeNode> stack = new ArrayDeque<>();
        preCheckStack.push(root);
        while (!preCheckStack.isEmpty()) {
            TreeNode current = preCheckStack.pop();
            stack.push(current);
            if (current.left != null) preCheckStack.push(current.left);
            if (current.right != null) preCheckStack.push(current.right);
        }
        while (!stack.isEmpty()) result.add(stack.pop().val);
        return result;
    }


}