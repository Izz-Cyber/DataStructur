package Stack;

import DoublyLinkedList.DoublyLinkedList;

public class DlinkedStack <E> implements Stack<E>{
        DoublyLinkedList<E>  dlist = new DoublyLinkedList<E>();

        public boolean isEmpty() {
            return dlist.isEmpty();
        }
        public int size() {
            return dlist.size();
        }
        public void push(E data) {
            dlist.addFirst(data);
        }
        public E pop() {
            return dlist.removeFirst();
        }
        public E top() {
            return dlist.getFirst();
        }
    }

