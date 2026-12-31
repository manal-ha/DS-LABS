package CircularLinkedList;

public class Main {
    public static void main(String[] args) {
        CircularLinkedList<Integer> clist=new CircularLinkedList<Integer>();
        clist.addFirst(11);
        clist.addFirst(22);
        clist.addFirst(33);
        clist.addLast(44);
        clist.addLast(55);

        System.out.println("-------------getFirst-------------");

        System.out.println(clist.getFirst());

        System.out.println("-------------getLast-------------");

        System.out.println(clist.getLast());
        clist.removeFirst();
        clist.removeLast();
        System.out.println("-------------display after removeFirst & removeLast -------------");
        clist.display();
        clist.rotate();
        System.out.println("-------------display after rotate -------------");
        clist.display();
    }
}
