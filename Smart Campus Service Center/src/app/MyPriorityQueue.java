package app;

public class MyPriorityQueue {

    private static class Node {

        ServiceRequest data;
        Node next;

        Node(ServiceRequest d) {
            data = d;
        }
    }
    private Node head;
    private int size = 0;

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    // هل a يجب أن يُعالج قبل b؟
    private boolean before(ServiceRequest a, ServiceRequest b) {
        if (a.getPriority() != b.getPriority()) {
            return a.getPriority() < b.getPriority();
        }
        return a.getArrivalOrder() < b.getArrivalOrder();
    }

    public void insert(ServiceRequest r) {
        Node n = new Node(r);
        if (head == null || before(r, head.data)) {
            n.next = head;
            head = n;
        } else {
            Node cur = head;
            while (cur.next != null && !before(r, cur.next.data)) {
                cur = cur.next;
            }
            n.next = cur.next;
            cur.next = n;
        }
        size++;
    }

    public ServiceRequest extractNext() {
        if (isEmpty()) {
            return null;
        }
        ServiceRequest r = head.data;
        head = head.next;
        size--;
        return r;
    }

    public ServiceRequest peek() {
        return isEmpty() ? null : head.data;
    }

    /**
     * حذف طلب برقمه (للتراجع). يرجع null إن لم يوجد.
     */
    public ServiceRequest removeById(int id) {
        if (head == null) {
            return null;
        }
        if (head.data.getRequestId() == id) {
            return extractNext();
        }
        for (Node c = head; c.next != null; c = c.next) {
            if (c.next.data.getRequestId() == id) {
                ServiceRequest r = c.next.data;
                c.next = c.next.next;
                size--;
                return r;
            }
        }
        return null;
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
            System.out.println("  (priority queue is empty)");
            return;
        }
        int i = 1;
        for (Node c = head; c != null; c = c.next) {
            System.out.println("  " + (i++) + ". " + c.data);
        }
    }
}
