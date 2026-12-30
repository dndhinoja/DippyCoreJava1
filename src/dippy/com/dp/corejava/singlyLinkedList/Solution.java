package dippy.com.dp.corejava.singlyLinkedList;

public class Solution {
    public ListNode Cut(ListNode head, int startIndex, int endIndex) {
        if(head==null || startIndex<0 || endIndex<0){
            return null;
        }
        if(head.next == head && head.val == startIndex)
            return null;

        ListNode pre = new ListNode(0);
        pre.next = head;

        ListNode pointer1 = pre;
        ListNode pointer2 = head;
        //0,2,9,8,1,3,4
        do{
                if(pointer2.val == startIndex){
                    if(startIndex != endIndex) {
                        while (pointer2.val != endIndex && pointer2.next != head) {
                            pointer2 = pointer2.next;
                        }
                    }
                    pointer1.next = pointer2.next;
                    return pre.next;
                }
            pointer1 = pointer1.next;
            pointer2 = pointer2.next;
            if(pointer2.next == head && pointer2.val == startIndex){
                pointer1.next = pointer2.next;
                return pre.next;
            }
        }while(pointer2 != head);
    return pre.next;
    }
}
