class Node {
    int data;
    Node next;
    Node(int data) {
        this.data = data;
        this.next = null;
    }
}
class LinkedList {
    Node head;
    void insertAtBeginning(int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }
    void insertAtEnd(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
    }
    void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }
    void search(int key) {
        Node temp = head;
        int position = 1;
        boolean found = false;
        while (temp != null) {
            if (temp.data == key) {
                System.out.println(key +
                    " Element found at position " + position);
                found = true;
                break;
            }
            temp = temp.next;
            position++;
        }
        if (!found) {
            System.out.println(key +
                " Element not found in Linked List");
        }
    }
    void delete(int key) {
        if (head == null) {
            System.out.println("Linked List is Empty");
            return;
        }
        if (head.data == key) {
            head = head.next;
            System.out.println(key + " Element deleted");
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            if (temp.next.data == key) {
                temp.next = temp.next.next;
                System.out.println(key + " Element deleted");
                return;
            }
            temp = temp.next;
        }
        System.out.println(key + " Element not found");
    }
    public static void main(String[] args) {
        LinkedList list = new LinkedList();
        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtEnd(30);
        list.insertAtEnd(40);
        System.out.println("Linked List:");
        list.display();
        list.search(30);
        list.search(50);
        System.out.println("Before Deletion:");
        list.display();
        list.delete(30);
        System.out.println("After Deletion:");
        list.display();
    }
}