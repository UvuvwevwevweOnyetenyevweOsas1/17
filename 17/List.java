class Node {
    int value;
    Node next;

    Node(int value) {
        this.value = value;
    }
}

public class List {

    private Node head;
    private int size = 0;

    // додати в кінець
    public void add(int value) {

        Node newNode = new Node(value);

        if (head == null) {
            head = newNode;
        } else {

            Node temp = head;

            while (temp.next != null) {
                temp = temp.next;
            }

            temp.next = newNode;
        }

        size++;
    }

    // додати за індексом
    public void addAt(int index, int value) {

        if (index < 0 || index > size) {
            System.out.println("wrong index");
            return;
        }

        Node newNode = new Node(value);

        if (index == 0) {
            newNode.next = head;
            head = newNode;
        } else {

            Node temp = head;

            for (int i = 0; i < index - 1; i++) {
                temp = temp.next;
            }

            newNode.next = temp.next;
            temp.next = newNode;
        }

        size++;
    }

    // видалити
    public void remove(int index) {

        if (index < 0 || index >= size) {
            System.out.println("wrong index");
            return;
        }

        if (index == 0) {
            head = head.next;
        } else {

            Node temp = head;

            for (int i = 0; i < index - 1; i++) {
                temp = temp.next;
            }

            temp.next = temp.next.next;
        }

        size--;
    }

    // отримати елемент
    public int get(int index) {

        if (index < 0 || index >= size) {
            System.out.println("wrong index");
            return -1;
        }

        Node temp = head;

        for (int i = 0; i < index; i++) {
            temp = temp.next;
        }

        return temp.value;
    }

    // кількість елементів
    public int getSize() {
        return size;
    }

    // кількість елементів у "буфері"
    // для списку це те саме
    public int getCapacity() {
        return size;
    }

    // вивід
    public void print() {

        Node temp = head;

        while (temp != null) {
            System.out.print(temp.value + " ");
            temp = temp.next;
        }

        System.out.println();
    }
}