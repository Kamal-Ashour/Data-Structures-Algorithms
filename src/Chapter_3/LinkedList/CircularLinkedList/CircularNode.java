package Chapter_3.LinkedList.CircularLinkedList;

class CircularNode<T> {
    T data;
    CircularNode<T> next;

    public CircularNode(T data) {
        this.data = data;
        this.next = null;
    }
}
