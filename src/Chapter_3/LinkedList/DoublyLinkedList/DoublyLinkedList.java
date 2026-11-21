package Chapter_3.LinkedList.DoublyLinkedList;

public class DoublyLinkedList<T> {
    Node<T> head;
    int size = 0;

    public void InsertAtBeginning(T data) {
        Node<T> NewNode = new Node<>(data);
        if (head == null) {
            head = NewNode;
        } else {
            NewNode.next = head;
            head.prev = NewNode;
            head = NewNode;
        }
        size++;
    }

    public void InsertAtEnd(T data) {
        Node<T> NewNode = new Node<>(data);
        if (head == null) {
            InsertAtBeginning(data);
        } else {
            Node<T> temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = NewNode;
            NewNode.prev = temp;
            size++;
        }

    }

    public void deleteFromBeginning() {
        if (head != null) {
            if (head.next != null) {
                head.next.prev = null;
            }
            head = head.next;
            size--;
        } else {
            System.out.println(" |^_^| ");
        }
    }

    public void deleteFromEnd() {
        if (head == null) {
            System.out.println(" |^_^|");
        } else if (head.next == null) {
            head = null;
            size--;
        } else {
            Node<T> temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.prev.next = null;
            size--;
        }
    }

    public boolean search(T data) {
        Node<T> temp = head;
        while (temp != null) {
            if (temp.data.equals(data)) {
                return true;
            }
            temp = temp.next;
        }
        return false;
    }

    public void reverse() {
        Node<T> temp = null;
        Node<T> current = head;
        while (current != null) {
            temp = current.prev;
            current.prev = current.next;
            current.next = temp;
            current = current.prev;
        }
        if (temp != null) {
            head = temp.prev;
        }

    }

    public void display() {
        Node<T> temp = head;
        if (isEmpty()) {
            System.out.println(" null ");
        } else {
            while (temp != null) {
                System.out.println(" Data : " + temp.data);
                temp = temp.next;
            }
        }
    }

    public void displayReverse() {
        Node<T> temp = head;
        if (isEmpty()) {
            return;
        }
        while (temp.next != null) {
            temp = temp.next;
        }
        while (temp != null) {
            System.out.println(" Data : " + temp.data);
            temp = temp.prev;
        }
        System.out.println("null");
    }

    public int getSize() {
        return this.size;

    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void clear() {
        this.head = null;
        this.size = 0;
    }

    public static void main(String[] args) {
        DoublyLinkedList<String> NameList = new DoublyLinkedList<>();

        System.out.println("------InsertAtBeginning-------");
        System.out.println("Inserting at beginning: Ali");
        NameList.InsertAtBeginning("Ali");
        System.out.println("Inserting at beginning: Omar");
        NameList.InsertAtBeginning("Omar");

        System.out.println("------InsertAtEnd-------");
        System.out.println("Inserting at end: Fadi");
        NameList.InsertAtEnd("Fadi");
        System.out.println("Inserting at end: Ahmad");
        NameList.InsertAtEnd("Ahmad");

        System.out.println("------IsEmpty-------");
        System.out.println("List Is Empty : " + NameList.isEmpty());

        System.out.println("------Size-------");
        System.out.println("The Size Of List : " + NameList.getSize());

        System.out.println("------Display-------");
        NameList.display();

        System.out.println("------DeleteFromBeginning-------");
        System.out.println("Deleting from beginning...");
        NameList.deleteFromBeginning();
        NameList.display();

        System.out.println("------DeleteFromEnd-------");
        System.out.println("Deleting from end...");
        NameList.deleteFromEnd();
        NameList.display();

        System.out.println("------Clear-------");
        NameList.clear();
        NameList.display();

    }
}
