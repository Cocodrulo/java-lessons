package software.cocodrulo.dev;

import software.cocodrulo.dev.Modules.LinkedList;

public class Main {
    public static void main(String[] args) {
        LinkedList<Integer> list = new LinkedList<Integer>(new Integer[] {1, 3, 2, 7, 8, 9});
        System.out.println(list.toString());
    }
}
