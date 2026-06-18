package software.cocodrulo.dev.Modules;

import java.util.Objects;

class Node <T> {
    private final T data;
    private Node<T> next;

    public Node(T data) {
        this.data = data;
    }

    public T data () {
        return data;
    }

    public Node<T> next () {
        return next;
    }

    public void setNext(Node<T> next) {
        this.next = next;
    }

    public String toString () {
        return String.format("Node[%s]", data.toString());
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Node<T> node = (Node<T>) o;
        return Objects.equals(data, node.data);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(data);
    }
}
