package CircularLinkedList;

public class Main {
    public static void main(String[] args) {
        CircularLinkedList<String> clist = new CircularLinkedList<String>();
        clist.addFirst("Gamdan");
        clist.addFirst("Daniel");
        clist.addFirst("Ali");
        clist.addLast("Izz");
        clist.addLast("Abdu");
        clist.removeFirst();
        clist.removeLast();
        clist.display();


    }
}
