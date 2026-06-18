package software.cocodrulo.dev.Modules;

import java.util.List;

public class LinkedList<T> {
    private Node<T> first;

    public LinkedList() {
        first = null;
    }

    public LinkedList(T data) {
        this.first = new Node<T>(data);
    }

    public LinkedList(List<T> list) {
        if (list.isEmpty()) {return;}
        this.first = new Node<T>(list.getFirst());
        list.forEach(x -> this.first.setNext(new Node<T>(x)));
    }

    public LinkedList(T[] list) {
        if (list.length == 0) {return;}
        this.first = new Node<T>(list[0]);
        Node<T> current = this.first;
        for (int i = 1; i < list.length; i++) {
            current.setNext(new Node<T>(list[i]));
            current = current.next();
        }
    }

    /*
    * RESUELVA A PARTIR DE AQUÍ
    * */

    public String toString() {
        Node<T> current = this.first;
        StringBuilder sb = new StringBuilder();
        sb.append("LinkedList{");
        while (current != null) {
            if (current.equals(this.first)) {
                sb.append(current.toString());
            } else {
                sb.append(String.format(" -> %s", current.toString()));
            }
            current = current.next();
        }
        sb.append("}");
        return sb.toString();
    }
}
