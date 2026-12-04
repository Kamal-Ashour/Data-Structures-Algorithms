package Quiz.Q3.CircularLinkedList;


public class SinglyCircularLinkedList<T> {
    CircularNode<T> head;

    public void insertAtBeginning(T data) {
        CircularNode<T> newNode = new CircularNode<>(data);
        if (head == null) {
            head = newNode;
            newNode.next = head;
        } else {
            CircularNode<T> temp = head;
            while (temp.next != head) {
                temp = temp.next;
            }
            temp.next = newNode;
            newNode.next = head;
            head = newNode;
        }
    }

    public void insertAtEnd(T data) {
        CircularNode<T> newNode = new CircularNode<>(data);
        if (head == null) {
            head = newNode;
            newNode.next = head;
        } else {
            CircularNode<T> temp = head;
            while (temp.next != head) {
                temp = temp.next;
            }
            temp.next = newNode;
            newNode.next = head;
        }
    }

    public void deleteFromBeginning() {
        if (head == null) {
            System.out.println();
        } else {
            if (head.next == head) {
                head = null;
            } else {
                CircularNode<T> temp = head;
                while (temp.next != head) {
                    temp = temp.next;
                }
                head = head.next;
                temp.next = head;
            }
        }
    }

    public void deleteFromEnd() {
        if (head == null) {
            System.out.println("|^_^|");
        } else {
            if (head.next == head) {
                head = null;
            } else {
                CircularNode<T> temp = head;
                CircularNode<T> prev = null;
                while (temp.next != head) {
                    prev = temp;
                    temp = temp.next;
                }
                prev.next = head;
            }
        }
    }

    public void display() {
        if (head != null) {
            CircularNode<T> temp = head;
            do {
                System.out.println("Data - " + temp.data);
                temp = temp.next;
            } while (temp != head);
            System.out.println("Back to head...");
        } else {
            System.out.println("|^_^|");
        }
    }

}
