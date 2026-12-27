import java.util.HashSet;

public class LinkedListCycle {

    // 141 E Linked List Cycle I 给一个链表，检查其是否存在循环
    // 142 M Linked List Cycle II 给一个链表，如果其存在循环则返回环的入口节点
    static void main() {
        ListNode c1 = new ListNode(-4);
        ListNode h1 = new ListNode(3, new ListNode(2, new ListNode(0, c1)));
        c1.next = h1.next;
        ListNode c2 = new ListNode(2);
        ListNode h2 = new ListNode(1, c2);
        c2.next = h2;
        ListNode h3 = new ListNode(1);
        ListNode c4 = new ListNode(4);
        ListNode h4 = new ListNode(1, new ListNode(2, new ListNode(3, c4)));
        c4.next = h4;
        // 141 E Linked List Cycle I
        System.out.println("h1, expected true, actual: " + hasCycle(h1));
        System.out.println("h1, expected true, actual: " + hasCycle(h2));
        System.out.println("h1, expected false, actual: " + hasCycle(h3));
        System.out.println("h1, expected true, actual: " + hasCycle(h4));
        // 142 M Linked List Cycle II
        System.out.println("h1, expected pos 1, val 2, actual: " + detectCycle(h1).val);
        System.out.println("h2, expected pos 0, val 1, actual: " + detectCycle(h2).val);
        System.out.println("h3, expected pos -1, val null, actual: " + detectCycle(h3));
        System.out.println("h4, expected pos 0, val 1, actual: " + detectCycle(h4).val);
    }

    static class ListNode {
        int val;
        ListNode next;

        ListNode(int x) {
            val = x;
            next = null;
        }

        ListNode(int x, ListNode next) {
            val = x;
            this.next = next;
        }

    }

    /*
     *
     * 141 E Linked List Cycle I
     *
     */

    // 快慢指针（Floyd判圈算法），两个指针一个快一个慢，如果存在循环两者一定在某个时间相遇，如果不存在则快指针一定先遇到null
    // O(n)时间复杂度O(1)空间复杂度
    // 如果链表中不存在环，则快指针一定先遇到null
    // 如果存在环，则在慢指针进入环之后，快指针和慢指针之间的距离（想象环形跑道，快指针在慢指针后面追慢指针）每次移动一定减一（快指针每次走2，慢指针每次
    //  走1，2-1=1，因此不会出现快指针在遇到慢指针之前超越慢指针的情况），因此快慢指针一定在某个时间点相遇，而相遇说明存在环
    // O(n)的原因是非环距离一定只走一遍，设为a；环内距离在慢指针进入环的时候快慢指针之间的距离最大是环的距离，设为b，而快指针在走过b个距离一定遇到慢指针，
    //  因此总距离为a+b一定小于等于链表总长n，因此O(n)
    // 0ms beats 100% 47mb beats 16.03-87.62% 不等
    public static boolean hasCycle(ListNode head) {
        if (head == null) return false;
        ListNode f = head, s = head;
        while (f.next != null && s != null) {
            s = s.next;
            f = f.next.next;
            if (s == f) return true;
            if (f == null) return false;
        }
        return false;
    }

    // hashset每次记录遇到的节点，若再次遇到同样的节点就说明有环，
    public static boolean hasCycleHashSet(ListNode head) {
        HashSet<ListNode> r = new HashSet<>();
        ListNode c = head;
        while (c != null) {
            if (r.contains(c)) return true;
            r.add(c);
            c = c.next;
        }
        return false;
    }

    /*
     *
     * 142 M Linked List Cycle II
     *
     */

    // 先检查是否存在环，逻辑同上；如果存在环则让第三个指针从头开始和慢指针一起走，快指针就不管了，第三个指针和慢指针相遇的时候一定是环的入口
    // 设链表入口到环入口的距离为a，快指针和慢指针相遇的时候在环中当前这一圈已经走的距离为b，还需要走c步到达环入口，环的总长度为L=b+c
    // 快慢指针相遇的时候慢指针走了a+b，而快指针一定走了2(a+b)，两者相差的距离一定等于kL，也就是两者相遇的时候快指针一定比慢指针多走k个环的距离
    // 因此2(a+b)-(a+b)=kL，得到a+b=kL=k(b+c)，即a=k(b+c)-b=(k-1)(b+c)+c，也就是说此时第三个指针走过a的距离到达环的入口的时候慢指针一定
    //  走了k-1圈环加上c的距离，去掉不重要的环的总长，意思就是第三个指针走过a的距离到达换入口的时候慢指针一定也到达环入口，此时两个指针相遇，因此能够
    //  作为环入口的判断
    // 1ms beats 18.96% 46.7mb beats 13.39-87.38%
    public static ListNode detectCycle(ListNode head) {
        if (head == null || head.next == null) return null;
        ListNode f = head, s = head, a = head;
        while (f.next != null && s != null) {
            s = s.next;
            f = f.next.next;
            if (s == f) break;
            if (f == null) return null;
        }
        while(a != null && s != null){
            if(a == s) return a;
            a = a.next;
            s = s.next;
        }
        return null;
    }
}