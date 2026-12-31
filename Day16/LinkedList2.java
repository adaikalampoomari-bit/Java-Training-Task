class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class LinkedList2 {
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
        if (head == null) {
            System.out.println("No Patients Available");
            return;
        }

        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("NULL");
    }

    void search(int key) {
        Node temp = head;
        int position = 1;
        boolean found = false;

        while (temp != null) {
            if (temp.data == key) {
                System.out.println("Patient Found!");
                System.out.println("Patient ID: " + key);
                System.out.println("Queue Position: " + position);
                found = true;
                break;
            }

            temp = temp.next;
            position++;
        }

        if (!found) {
            System.out.println("Patient Not Found");
        }
    }

    void delete(int key) {
        if (head == null) {
            System.out.println("No Patients Available");
            return;
        }

        if (head.data == key) {
            head = head.next;
            System.out.println("Patient Discharged Successfully");
            return;
        }

        Node temp = head;

        while (temp.next != null) {
            if (temp.next.data == key) {
                temp.next = temp.next.next;
                System.out.println("Patient Discharged Successfully");
                return;
            }

            temp = temp.next;
        }

        System.out.println("Patient Not Found");
    }

    public static void main(String[] args) {
        LinkedList list = new LinkedList();

        list.insertAtEnd(201);
        System.out.println("Patient Registered Successfully");

        list.insertAtEnd(202);
        System.out.println("Patient Registered Successfully");

        list.insertAtBeginning(200);
        System.out.println("Emergency Patient Registered Successfully");

        list.insertAtEnd(203);
        System.out.println("Patient Registered Successfully");

        System.out.println("\nCurrent Patient Queue:");
        list.display();

        list.search(202);

        list.delete(200);

        System.out.println("\nUpdated Patient Queue:");
        list.display();
    }
}
