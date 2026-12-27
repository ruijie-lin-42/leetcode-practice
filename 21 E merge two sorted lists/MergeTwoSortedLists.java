public class MergeTwoSortedLists {

    static class ListNode{
        int val;
        ListNode next;
        ListNode(){};
        ListNode(int val){this.val = val;}
        ListNode(int val, ListNode next){this.val = val;this.next = next;}
    }

    public static void main(String[] args){
        ListNode list1 = new ListNode(1, new ListNode(2, new ListNode(4)));
        ListNode list2 = new ListNode(1, new ListNode(3, new ListNode(4)));
        ListNode current = mergeTwoLists(list1, list2);
        while(current != null){
            System.out.println(current.val);
            current = current.next;
        }
    }

    public static ListNode mergeTwoLists(ListNode list1, ListNode list2){
        if(list1 == null && list2 == null){
            return null;
        }
        ListNode head = new ListNode();
        ListNode current = head;
        while(list1 != null && list2 != null){
            if(list1.val <= list2.val){
                current.val = list1.val;
                list1 = list1.next;
            }else{
                current.val = list2.val;
                list2 = list2.next;
            }
            current.next = new ListNode();
            current = current.next;
        }
        while(list1 != null){
            current.val = list1.val;
            if(list1.next != null){
                current.next = new ListNode();
                current = current.next;
            }
            list1 = list1.next;
        }
        while(list2 != null){
            current.val = list2.val;
            if(list2.next != null){
                current.next = new ListNode();
                current = current.next;
            }
            list2 = list2.next;
        }
        return head;
    }

}

