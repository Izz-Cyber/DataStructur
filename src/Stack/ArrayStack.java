package Stack;

public class ArrayStack<E> implements Stack<E> {
    private E arr[];
    private int t = -1;
    private static final int CAPACITY = 1000;

    public ArrayStack() {
       // arr = (E[]) new Object[CAPACITY];
        this(CAPACITY);
    }
    public ArrayStack(int c) {
        arr = (E[]) new Object[c];
    }

    @Override
    public boolean isEmpty() {
        return false;
    }

    @Override
    public int size() {
        return 0;
    }

    @Override
    public void push(E data) {
        if (size() == arr.length) {
            System.out.println("Stack is full");
            //throw new IllegalArgumentException("Can't add more, Stack is full");
        }
        else  {
            arr[++t] = data;
        }
    }

    @Override
    public E pop() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
        }
        E delete = arr[t];
        arr[t] = null;
        t--;
        return delete;
    }

    @Override
    public E top() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return null;
        }
        return arr[t];
    }
}
