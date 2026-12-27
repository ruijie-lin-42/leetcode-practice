import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class BinaryTreeInorderTraversal {

    // 给一个二叉树，返回包含其中序遍历的节点的list
    static void main() {
        TreeNode root = new TreeNode(1, null, new TreeNode(2, new TreeNode(3), null));
        List<Integer> result = inorderTraversal(root);
        System.out.println(result);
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

    // 递归调用
    // 0ms beats 100% 43.58mb beats 14.98%
    public static List<Integer> inorderTraversal(TreeNode root) {
        if (root == null) return new ArrayList<>();
        List<Integer> r = new ArrayList<>(inorderTraversal(root.left));
        r.add(root.val);
        r.addAll(inorderTraversal(root.right));
        return r;
    }

}