public class LinkedList503 {


    public static void printString(Node current, Node head){
        current = head;
        while (current != null){
            System.out.println(current.value);
            current = current.next;
        }
    }

    public static void main(String[] args) {

        Node node0 = new Node(0);
        Node node1 = new Node(1);
        Node node2 = new Node(2);
        Node node3 = new Node(3);
        Node node4 = new Node(4);


        node0.next = node1;
        node1.next = node2;
        node2.next = node3;
        node3.next = node4;
        node4.next = null;

        Node head = node0;
        Node current = head;

        System.out.println("Текущий список:");
        printString(current, head);


        System.out.println();
        System.out.println("3) Добавить новый узел");
        Node node5 = add(5);
        node4.next = node5;
        printString(current, head);


        System.out.println();
        System.out.println("4) Добавить новый узел  позиции n");

        int n = 3;
        current = head;
        Node node6 = add(6, n, current);
        node2.next = node6;
        printString(current, head);


        System.out.println();
        System.out.println("5) Удалить последний элемент, вернуть удалённое значение");

        current = head;
        int deletedValue = pop(current);
        printString(current, head);
        System.out.println( "Удалённое значение: " + deletedValue);

        System.out.println();
        System.out.println("6) Удалить элемент с позиции n");

        n = 3;
        current = head;
        deletedValue = remove(current, n);
        printString(current, head);
        System.out.println( "Удалённое значение: " + deletedValue);

        System.out.println();
        System.out.println("7) Вывести кол-во узлов");

        current = head;
        System.out.println(size(current));

        System.out.println();
        System.out.println("8) Проверка в отдельном классе LinkedListTest");


        LinkedListTest.printString(current, head);
    }



    public static Node add(int number){
        return new Node(number);
    }

    public static Node add(int number, int n, Node current){
        Node New = new Node(number);

        for (int i = 0; i < n; i++){
            current = current.next;
        }

        New.next = current.next;
        return New;
    }

    public static int pop(Node current){
        while (current.next.next != null){
            current = current.next;
        }
        int deletedValue = current.next.value;
        current.next = null;
        return deletedValue;
    }

    public static int remove(Node current, int n){
        for (int i = 0; i < n - 1; i++){
            current = current.next;
        }
        int deletedValue = current.next.value;
        current.next = current.next.next;
        return deletedValue;
    }

    public static int size(Node current){
        int count = 0;
        while (current != null){
            current = current.next;
            count++;
        }
        return count;
    }

}
