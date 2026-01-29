package SinglyLinkedList;

public class Main {
    public static void main(String[] args) {
        SinglyLinkedList<Integer> list = new SinglyLinkedList<Integer>();
        // print the size of List
        int size = list.size();
         System.out.println(size);
         //System.out.println(list.size());

        // to ensure if is the list is empty or not
        System.out.println(list.isEmpty());

        // add data to the First of list
        list.addFirst(10);
        list.addFirst(5);
        list.display();
        System.out.println("The Array Is Empty: " + list.isEmpty());
        System.out.println("Size of array: " + list.size());

        // print first data
        System.out.println("Get First Data: " + list.getFirst());

        // remove First Node
        System.out.println("Remove First Data: " + list.removeFirst());
        list.display();

        // add Node to the end of list
        list.addLast(15);
        list.display();
        System.out.println("Size of array: " + list.size());
        System.out.println("The Last Data in List: " + list.getLast());

        // remove last node
        list.removeLast();
        list.display();
        System.out.println("Size of array: " + list.size());




    }
}
