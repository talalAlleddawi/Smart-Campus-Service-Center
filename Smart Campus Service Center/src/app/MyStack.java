package app;


public class MyStack {

    private Operation[] data;
    private int top = -1; // فهرس آخر عنصر

    public MyStack(int capacity) {
        data = new Operation[capacity];
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == data.length - 1;
    }

    public int size() {
        return top + 1;
    }

    public boolean push(Operation op) {
        if (isFull()) {
            return false;
        }
        data[++top] = op;
        return true;
    }

    public Operation pop() {
        if (isEmpty()) {
            return null;
        }
        Operation op = data[top];
        data[top--] = null;
        return op;
    }

    public Operation peek() {
        return isEmpty() ? null : data[top];
    }
}
