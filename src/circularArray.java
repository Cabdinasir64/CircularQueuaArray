import java.util.NoSuchElementException;

class CircularArray<T> {
    private final static int FixedSize = 5;
    private int front;
    private int last = 0;
    private int count;
    private T[] queue;

    public CircularArray(int sizeArray) {
        front = 0;
        last = 0;
        count = 0;
        queue = (T[]) new Object[sizeArray];
    }
    public CircularArray() {
        this(FixedSize);
    }

    public int size() {
        return count;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public boolean isFull(){
        return count == queue.length;
    }

    void enqueue (T element) {
        if (isFull()) {
            throw new NoSuchElementException("Queue is full");
        }
        if (checkDuplicate(element)){
            System.out.println("This element already in use");
            return;
        }
        queue[last] = element;
        last = (last + 1) % queue.length;
        count++;
    }

    public T dequeue() {
        if (isEmpty())
            throw new NoSuchElementException("Queue is Empty");
        T out = queue[front];
        queue[front] =null;
        front = (front + 1) % queue.length;
        count--;
        return out;
    }

    void ElementSearch(T element) {
        int idx = front;
        for (int i= 0; i < count; i++){
            if (queue[idx] == element){
                System.out.println("found element is : "+ queue[idx]);
                return;
            }
            idx = (idx + 1) % queue.length;
        }
        System.out.println("Element not Found");
    }

    boolean checkDuplicate(T element){
        int idx = front;
        for (int i =0; i < count; i++) {
            if (queue[idx] == element)
                return true;
            idx = (idx + 1) % queue.length;
        }
        return false;
    }

    void display() {
        if (isEmpty())
            throw new NoSuchElementException("Queue is Empty");
        int idx = front;
        for (int i = 0; i < count; i++) {
            System.out.print(queue[idx] + " ");
            idx = (idx + 1) % queue.length;
        }
        System.out.println();
    }

}