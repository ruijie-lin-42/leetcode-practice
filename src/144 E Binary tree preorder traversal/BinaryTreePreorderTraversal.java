import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Deque;

public class BinaryTreePreorderTraversal {

    // 给一个树，进行preorder遍历
    static void main() {
        TreeNode root = new TreeNode(1, new TreeNode(2, new TreeNode(4), new TreeNode(5, new TreeNode(6), new TreeNode(7))), new TreeNode(3, null, new TreeNode(8, new TreeNode(9), null)));
        System.out.println("循环版本：" + preorderTraversal(root));
        System.out.println("递归版本：" + preorderTraversalRecursion(root));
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
    // 0ms beats 100% 43.28mb beats 32.81%
    public static List<Integer> preorderTraversalRecursion(TreeNode root) {
        if (root == null) return new ArrayList<>();
        List<Integer> result = new ArrayList<>();
        result.add(root.val);
        result.addAll(preorderTraversalRecursion(root.left));
        result.addAll(preorderTraversalRecursion(root.right));
        return result;
    }

    // 循环解，主要就是用了一个栈，先往栈里加入root节点，然后循环遍历至栈空，期间由于是preorder所以先把当前节点的数值加入结果列表中，然后再加入
    //  右子节点和左子节点，模拟循环调用的栈
    // 0ms beats 100% 43.31mb beats 15.09%
    public static List<Integer> preorderTraversal(TreeNode root) {
        if(root == null) return new ArrayList<>();
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);
        List<Integer> result = new ArrayList<>();
        while(!stack.isEmpty()){
            TreeNode current = stack.pop();
            result.add(current.val);
            if(current.right != null){
                stack.push(current.right);
            }
            if(current.left != null){
                stack.push(current.left);
            }
        }
        return result;
    }

}