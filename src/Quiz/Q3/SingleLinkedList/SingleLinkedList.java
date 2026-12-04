package Quiz.Q3.SingleLinkedList;

public class SingleLinkedList<T> {
    class Node<T> {
        T data;
        Node<T> next;

        public Node(T data) {
            this.data = data;
            this.next = null;
        }
    }
    Node<T> head;
    int size;

    public SingleLinkedList() {
        this.head = null;
        this.size = 0;
    }

    public void InsertAtBeginning(T data) {
        Node<T> newNode = new Node<>(data);
        newNode.next = head;
        head = newNode;
        size++;
    }

    public void DeleteFromBeginning() {
        if (!IsEmpty()) {
            head = head.next;
            size--;
        } else {
            System.out.println("Empty Linked List");
        }
    }

    public void InsertAtEnd(T data) {
        Node<T> newNode = new Node<>(data);
        if (IsEmpty()) {
            InsertAtBeginning(data);
        } else if (head.next == null) {
            head.next = newNode;
            size++;
        } else {
            Node<T> current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
            size++;
        }
    }

    public void DeleteFromEnd() {
        if (IsEmpty()) {
            System.out.println("List Is Empty ...");
        } else if (head.next == null) {
            head = null;
            size--;
        } else {
            Node<T> cureent = head;
            while (cureent.next.next != null) {
                cureent = cureent.next;
            }
            cureent.next = null;
            size--;
        }
    }

    public void Delete(T data) {
        if (IsEmpty()) {
            System.out.println("List Is Empty ...");
            return;
        }
        if (head.data.equals(data)) {
            head = head.next;
            size--;
            return;
        }
        Node<T> current = head;
        while (current.next != null && !current.next.data.equals(data)) {
            current = current.next;
        }
        if (current.next == null) {
            System.out.println("Value Not Found ...");
        } else {
            current.next = current.next.next;
            size--;
        }
    }
    public void display() {
        Node<T> current = head;
        if (IsEmpty()) {
            System.out.println("List Is Empty");
        } else {
            while (current != null){
                System.out.print(current.data + " ");
                current = current.next;
            }
            System.out.println("");
        }
    }

    public boolean Search(T data) {
        Node<T> current = head;
        while (current != null) {
            if (current.data.equals(data)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public boolean IsEmpty() {
        return head == null;
    }

    public int Size() {
        return this.size;
    }

    public void clear() {
        this.head = null;
        this.size = 0;
    }


}
