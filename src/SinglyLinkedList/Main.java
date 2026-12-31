
package SinglyLinkedList;

public class Main {
    public static void main(String[] args) {
        SinglyLinkedList<String> slist = new SinglyLinkedList<String>();

        slist.addFirst("A");
        slist.addFirst("B");
        slist.addFirst("C");
        slist.addFirst("D");
        slist.addLast("E");
        slist.addLast("F");


        System.out.println(slist.getFirst());
        System.out.println(slist.getLast());
        slist.removeFirst();
        slist.removeLast();
        slist.display();

    }

}
