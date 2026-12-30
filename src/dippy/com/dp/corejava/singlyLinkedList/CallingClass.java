package dippy.com.dp.corejava.singlyLinkedList;

public class CallingClass {
    public static void main(String[] args) {
        ListNode node1 = new ListNode(2);
        ListNode node2 = new ListNode(9);
        ListNode node3 = new ListNode(8);
        ListNode node4 = new ListNode(1);
        ListNode node5 = new ListNode(3);
        ListNode node6 = new ListNode(4);

        //node1.next = node1;
        node1.next = node2;
        node2.next = node3;
        node3.next = node4;
        node4.next = node5;
        node5.next = node6;
        node6.next = node1;

        Solution solution = new Solution();
        ListNode cutList = solution.Cut(node1, 2, 2);

        // Print the linked list
        ListNode current = cutList;
        if (current == null) {
            System.out.println("The cut list is empty.");
            return;
        }else {
            while (current.next != node1) {
                System.out.print(current.val + " ");
                current = current.next;
            }
            System.out.print(current.val + " ");
        }
    }
}
