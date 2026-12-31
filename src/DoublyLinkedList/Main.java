package DoublyLinkedList;

public class Main {
    public static void main(String[] args) {
        DoublyLinkedList<Integer> dlist=new DoublyLinkedList<Integer>();
        dlist.addFirst(11);
        dlist.addFirst(22);
        dlist.addFirst(33);
        dlist.addLast(44);
        dlist.addLast(55);
        dlist.addLast(66);

        System.out.println("------------getFirst------------");
        System.out.println(dlist.getFirst());
        System.out.println("------------getLast------------");
        System.out.println(dlist.getLast());
        System.out.println("------------display------------");
        dlist.display();
        System.out.println();


        dlist.removeFirst();
        dlist.removeLast();
        dlist.removeSecond();

        System.out.println("------------getFirst after removeFirst ------------");
        System.out.println(dlist.getFirst());
        System.out.println("------------getLast after removeLast------------");
        System.out.println(dlist.getLast());
        System.out.println("------------ The final display------------");
        dlist.display();

    }
}
