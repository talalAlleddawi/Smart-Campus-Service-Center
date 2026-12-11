package app;

public class MyQueue {

    private static class Node {

        ServiceRequest data;
        Node next;

        Node(ServiceRequest d) {
            data = d;
        }
    }
    private Node head, tail;
    private int size = 0;

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public void enqueue(ServiceRequest r) {          // إضافة في النهاية O(1)
        Node n = new Node(r);
        if (tail == null) {
            head = tail = n;
        } else {
            tail.next = n;
            tail = n;
        }
        size++;
    }

    public ServiceRequest dequeue() {                // إزالة الأقدم O(1)
        if (isEmpty()) {
            return null;
        }
        ServiceRequest r = head.data;
        head = head.next;
        if (head == null) {
            tail = null;
        }
        size--;
        return r;
    }

    public ServiceRequest peek() {
        return isEmpty() ? null : head.data;
    }

    // تُستخدم فقط عند التراجع (Undo) عن معالجة طلب
    public void addFirst(ServiceRequest r) {
        Node n = new Node(r);
        n.next = head;
        head = n;
        if (tail == null) {
            tail = n;
        }
        size++;
    }

    // تُستخدم فقط عند التراجع عن إضافة طلب: حذف آخر عنصر O(n)
    public ServiceRequest removeLast() {
        if (isEmpty()) {
            return null;
        }
        ServiceRequest r = tail.data;
        if (head == tail) {
            head = tail = null;
        } else {
            Node cur = head;
            while (cur.next != tail) {
                cur = cur.next;
            }
            cur.next = null;
            tail = cur;
        }
        size--;
        return r;
    }

    public boolean containsId(int id) {
        for (Node c = head; c != null; c = c.next) {
            if (c.data.getRequestId() == id) {
                return true;
            }
        }
        return false;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("  (queue is empty)");
            return;
        }
        int i = 1;
        for (Node c = head; c != null; c = c.next) {
            System.out.println("  " + (i++) + ". " + c.data);
        }
    }
}
