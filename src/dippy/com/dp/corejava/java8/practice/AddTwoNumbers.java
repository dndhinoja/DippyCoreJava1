package dippy.com.dp.corejava.java8.practice;

public class AddTwoNumbers {
    public static void main(String[] args) {
        ListNode listNode4 = new ListNode(9);
        ListNode listNode3 = new ListNode(9, listNode4);
        ListNode listNode2 = new ListNode(9, listNode3);
        ListNode listNode1 = new ListNode(9, listNode2);
        ListNode listNode0 = new ListNode(9, listNode1);

        ListNode listNode22 = new ListNode(9);
        ListNode listNode11 = new ListNode(9, listNode22);
        ListNode listNode00 = new ListNode(9, listNode11);

        AddTwoNumbers addTwoNumbers = new AddTwoNumbers();
        addTwoNumbers.addTwoNumbers(listNode0, listNode00);

    }
//[9,9,9,9,9,9,9]
//[9,9,9,9]

    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {

        ListNode l3 = new ListNode(-1);
        ListNode l4 = l3;
        ListNode temp = null;
        int carry = 0;

        while (l1 != null || l2 != null) {
            if (temp == null) {
                temp = new ListNode();
                int x = (l1 != null) ? l1.val : 0;
                int y = (l2 != null) ? l2.val : 0;
                temp.val = (x + y + carry)%10;
                carry = (x + y + carry) / 10;
                l4.val = temp.val;
                if (l1 != null) l1 = l1.next;
                if (l2 != null) l2 = l2.next;
                temp = temp.next;
                if (l1 != null || l2 != null)
                    l4 = l4.next = new ListNode(-1);
                continue;
            }
        }
        if(carry!=0){
            l4 = l4.next = new ListNode(carry);
        }

//        int carry = 0;
//        ListNode list = new ListNode();
//        ListNode list1 = list;
//
//        while (l1 != null || l2 != null) {
//            int x = (l1 != null) ? l1.val : 0;
//            int y = (l2 != null) ? l2.val : 0;
//            int sum = x + y + carry;
//
//            list.next = new ListNode(sum % 10);
//            carry = sum / 10;
//            list = list.next;
//
//            if (l1 != null) l1 = l1.next;
//            if (l2 != null) l2 = l2.next;
//        }
//
//        if (carry > 0) {
//            list.next = new ListNode(carry);
////        }
//
//        return list1.next;
        return l3;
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
