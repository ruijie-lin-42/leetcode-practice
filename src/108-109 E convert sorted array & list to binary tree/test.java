import java.util.Arrays;

class TreeNode {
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

class ListNode {
    int val;
    ListNode next;

    ListNode() {
    }

    ListNode(int val) {
        this.val = val;
    }

    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
}

public class test {

    static void main(String[] args) {
        int[] nums = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        ListNode head = new ListNode(-10, new ListNode(-3, new ListNode(0, new ListNode(5, new ListNode(9)))));
        sortedListToBST(head);
    }

    public static TreeNode sortedArrayToBST(int[] nums) {
        if (nums.length == 0) {
            return null;
        } else if (nums.length == 1) {
            return new TreeNode(nums[0]);
        }
        int middle = (int) Math.floor(nums.length / 2);
        TreeNode left = middle == 0 ? null : sortedArrayToBST(Arrays.copyOfRange(nums, 0, middle));
        TreeNode right = middle == nums.length - 1 ? null : sortedArrayToBST(Arrays.copyOfRange(nums, middle + 1, nums.length));
        TreeNode head = new TreeNode(nums[middle], left, right);
        return head;
    }

    public static TreeNode sortedListToBST(ListNode head) {
        if(head == null){
            return null;
        }else if(head.next == null){
            return new TreeNode(head.val);
        }
        ListNode middle = head;
        ListNode counter = head;
        ListNode prev = head;
        while(counter != null && counter.next != null){
            prev = middle;
            middle = middle.next;
            counter = counter.next.next;
        }
        //System.out.println(prev.val + " " + middle.val + " " + (counter == null ? "null" : counter.val));
        prev.next = null;
        TreeNode left = sortedListToBST(head);
        TreeNode right = sortedListToBST(middle);
        System.out.println(middle.val + " " + (left == null ? "null" : left.val) + " " + (right == null ? "null" : right.val));
        //System.out.println(left == null ? "null" : (left.left == null ? "null" : left.left.val) + " " + left.val + " " + (left.right == null ? "null" : left.right.val));
        //System.out.println(right == null ? "null" : (right.left == null ? "null" : right.left.val) + " " + right.val + " " + (right.right == null ? "null" : right.right.val));
        return new TreeNode(middle.val, left, right);
    }
}