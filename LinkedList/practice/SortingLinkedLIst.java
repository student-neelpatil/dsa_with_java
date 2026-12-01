

public class SortingLinkedLIst {

    private class Node {
        int value;
        Node next;

        Node(int value) {
            this.value = value;
        }

        Node(int value, Node next) {
            this.value = value;
            this.next = next;
        }

    }

    private Node head;
    private Node tail;
    int size;

    public SortingLinkedLIst() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    public void insertAtbeginning(int element) {
        Node node = new Node(element);

        if (head == null) {
            head = node;
            tail = node;
            return;
        }

        node.next = head;
        head = node;
        size += 1;
    }

    public void sorting() {
        if (head == null) {
            return;
        }

        if (head.next == null) {
            return;
        }

        Node i = head;
        Node j = i.next;

        while (j.next != null) {
            if (i.value > j.value) {
                i.next = j.next;
                j.next = i;
                head = i.next;
                i = i.next;
                j = j.next;
            } else {
                i = i.next;
                j = j.next;
            }
        }

    }

    public void printlist() {

        if (head == null) {
            return;
        }

        Node current = head;

        while (current != null) {

            System.out.print(current.value + "->");
            current = current.next;
        }

        System.out.println("Null");

    }

    public static void main(String[] args) {

        SortingLinkedLIst sl = new SortingLinkedLIst();

        sl.insertAtbeginning(2);
        sl.insertAtbeginning(6);
        sl.insertAtbeginning(1);
        sl.insertAtbeginning(3);
        sl.insertAtbeginning(5);
        System.out.println("original linkedlist");
        sl.printlist();
        System.out.println("sorted linkedlist");
        sl.sorting();
        sl.printlist();
    }

}
