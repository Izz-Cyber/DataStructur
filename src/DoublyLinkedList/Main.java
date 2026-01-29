package DoublyLinkedList;

public class Main {
    public static void main(String[] args) {
        DoublyLinkedList<Integer> dList = new DoublyLinkedList<Integer>();
        dList.addFirst(1);
        dList.addLast(2);
        dList.display();
        dList.addLast(3);
        dList.addFirst(4);
        dList.removeFirst();
        dList.removeLast();
        dList.display();
    }
}
