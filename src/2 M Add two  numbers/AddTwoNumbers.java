public class AddTwoNumbers {

    // 给两个链表，分别表示储存两个数字，不过是倒序的，比如说708就是8->0->7
    // 目标是计算出两个数字的和，以相同的链表形式返回
    static void main() {
        ListNode node = addTwoNumbers(
                new ListNode(9, new ListNode(9, new ListNode(9, new ListNode(9, new ListNode(9, new ListNode(9)))))),
                new ListNode(9, new ListNode(9, new ListNode(9))));
        while (node != null) {
            System.out.print(node.val + " ");
            node = node.next;
        }
        System.out.println();
    }

    // 给定的链表节点定义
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

    // 循环一遍，每个节点上的数字相加得到的数字，超出10就取模，没超就无所谓，然后储存一个是否进位的byte
    // 由于输入和输出都是倒序的，所以计算顺序天然就是从个位开始然后才往高位走，也无需额外考虑结果链表的数字顺序
    // 1ms beats 100% 46.4mb beats 57-76%
    public static ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode current = new ListNode(), head = current;
        byte add = 0b0, num;
        while (l1 != null || l2 != null) {
            num = (byte) (((l1 == null ? 0 : l1.val) + (l2 == null ? 0 : l2.val)) + add);
            if (num >= 10) {
                current.val = num % 10;
                add = 0b1;
            } else {
                current.val = num;
                add = 0b0;
            }
            if ((l1 != null && l1.next != null) || (l2 != null && l2.next != null)) {
                current.next = new ListNode();
                current = current.next;
            } else if (add == 1) {
                current.next = new ListNode(1);
            }
            l1 = l1 == null ? null : l1.next;
            l2 = l2 == null ? null : l2.next;
        }
        return head;
    }

}