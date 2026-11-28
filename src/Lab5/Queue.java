package Lab5;

public class Queue<T> {

    private T[] items;
    private int front; // first element of the queue
    private int rear;  // last element of the queue
    private int count;

    @SuppressWarnings("unchecked")
    public Queue(int capacity) {
        items = (T[]) new Object[capacity];

        front = 0;
        rear = -1;
        count = 0;
    }

    public void enqueue(T value) {
        // Step 1 Check whether the queue is full.

        // Step 2: Calculate the next rear position.

        // Step 3: Insert the new element into the array.

        // Step 4: Increase count.
    }

    public T dequeue() {
        // TODO: Check whether the queue is empty.

        // TODO: Store the element at the front position.

        // TODO: Move front to the next position.

        // TODO: Decrease count.

        // TODO: Return the removed element.
        return null ;
    }

    public T peek() {
        // TODO: Check whether the queue is empty.

        // TODO: Return the front element without removing it.
        return null;
    }

    public boolean isEmpty() {
        // TODO: Check whether count is zero.
        return false;
    }

    public boolean isFull() {
        // TODO: Check whether count equals the array capacity.
        return false;
    }

    public int size() {
        // TODO: Return the number of elements.
        return 5;
    }

    @Override
    public String toString() {

        StringBuilder result = new StringBuilder("[");

        for (int i = 0; i < count; i++) {

            int index = front + i;

            result.append(items[index]);

            if (i < count - 1) {
                result.append(", ");
            }
        }

        result.append("]");

        return result.toString();
    }

}

