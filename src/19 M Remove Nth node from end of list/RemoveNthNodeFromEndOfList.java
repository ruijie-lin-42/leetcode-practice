public class RemoveNthNodeFromEndOfList {

    // 给一个链表，给一个数字n，移除链表从尾部往前数第n个节点（n是以1为底的，即链表尾部节点为n=1）
    // 题目保证n一定在链表长度之内
    static void main() {
        print(removeNthNodeFromEnd(new ListNode(1, new ListNode(2, new ListNode(3, new ListNode(4, new ListNode(5))))), 2));
        print(removeNthNodeFromEnd(new ListNode(1), 1));
        print(removeNthNodeFromEnd(new ListNode(1, new ListNode(2)), 1));
        print(removeNthNodeFromEnd(new ListNode(1, new ListNode(2)), 2));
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

    // 维护两个指针，前指针和后指针中间需要隔开n个节点，换句话说前指针走n步可以走到后指针
    // 也就是说，当后指针遇到null或者后指针的下一个为null的时候，就说明前指针指向的节点的下一位或者链表头部需要被移除
    // 如果链表长度为1，也就是只有头节点，那么由于n一定在链表长度之内，因此移除后链表将不包含任何节点，直接返回null
    // 后指针为null只有一种情况，即一开始移动后指针到指定位置的时候由于n等于链表长度移动到了链表尾部的下一个，即null，此时只有移除链表头部一种情况，
    //  那我们就直接返回链表头部的下一个节点
    // 后指针的下一个为null就说明后指针移动到了链表尾部，此时往前数n个节点，也就是前指针指向的节点的下一个就是倒数第n个节点，因此移除前指针指向的节点的下一个节点
    // 0ms beats 100% 43.96mb beats 6.85-59.94%
    // O(n)时间复杂度，O(1)空间复杂度
    public static ListNode removeNthNodeFromEnd(ListNode head, int n) {
        if (head.next == null) return null;
        ListNode current = head, after = head;
        for (int i = 0; i < n; i++) {
            after = after.next;
        }
        while (after != null && after.next != null) {
            current = current.next;
            after = after.next;
        }
        if (after == null) return head.next;
        current.next = current.next.next;
        return head;
    }

    // 打印链表的函数
    private static void print(ListNode head) {
        if (head == null) {
            System.out.println("This is an empty list!");
            return;
        }
        ListNode current = head;
        while (current != null) {
            System.out.print(current.val);
            if (current.next != null) System.out.print("-");
            current = current.next;
        }
        System.out.println();
    }

}