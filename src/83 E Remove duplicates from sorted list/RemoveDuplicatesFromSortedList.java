public class RemoveDuplicatesFromSortedList {

    // 给一个按顺序排列好的链表，删除链表中所有重复的元素
    static void main() {
        ListNode result = deleteDuplicates(new ListNode(1, new ListNode(1, new ListNode(1))));
        while (result != null) {
            System.out.print(result.val + " ");
            result = result.next;
        }
    }

    // 直接遍历一遍，如果当前节点和上一个节点的值一致则把上一个节点的next指针指向当前节点的下一个节点，如果不一致就上一个节点和当前节点继续遍历
    // 0ms beats 100% 45.3-45.78mb beats 5.6%-85.34%不等
    public static ListNode deleteDuplicates(ListNode head) {
        if (head == null) return null;
        ListNode before = head, current = head.next;
        while (current != null) {
            if (before.val == current.val) {
                before.next = current.next;
                current = current.next;
            } else {
                before = current;
                current = current.next;
            }
        }
        return head;
    }

    public static class ListNode {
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

}
