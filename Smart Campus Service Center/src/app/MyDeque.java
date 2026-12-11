package app;

public class MyDeque {

    private ServiceRequest[] arr;
    private int front = 0;   // فهرس أول عنصر
    private int size = 0;

    public MyDeque(int capacity) {
        arr = new ServiceRequest[capacity];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == arr.length;
    }

    public int size() {
        return size;
    }

    private int rearIndex() {
        return (front + size - 1) % arr.length;
    }

    public boolean addFront(ServiceRequest r) {
        if (isFull()) {
            return false;
        }
        front = (front - 1 + arr.length) % arr.length;
        arr[front] = r;
        size++;
        return true;
    }

    public boolean addRear(ServiceRequest r) {
        if (isFull()) {
            return false;
        }
        arr[(front + size) % arr.length] = r;
        size++;
        return true;
    }

    public ServiceRequest removeFront() {
        if (isEmpty()) {
            return null;
        }
        ServiceRequest r = arr[front];
        arr[front] = null;
        front = (front + 1) % arr.length;
        size--;
        return r;
    }

    public ServiceRequest removeRear() {
        if (isEmpty()) {
            return null;
        }
        int idx = rearIndex();
        ServiceRequest r = arr[idx];
        arr[idx] = null;
        size--;
        return r;
    }

    public ServiceRequest peekFront() {
        return isEmpty() ? null : arr[front];
    }

    public ServiceRequest peekRear() {
        return isEmpty() ? null : arr[rearIndex()];
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("  (deque is empty)");
            return;
        }
        for (int i = 0; i < size; i++) {
            System.out.println("  " + (i + 1) + ". " + arr[(front + i) % arr.length]);
        }
    }
}


