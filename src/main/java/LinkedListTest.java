public class LinkedListTest {


    public static void printString(Node current, Node head) {
        current = head;
        while (current != null) {
            System.out.println(current.value);
            current = current.next;
        }
    }
}
