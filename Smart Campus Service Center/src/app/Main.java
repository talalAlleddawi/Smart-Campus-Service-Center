package app;

import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static MyStack history = new MyStack(100);
    static MyQueue normalQ = new MyQueue();
    static MyPriorityQueue priorityQ = new MyPriorityQueue();
    static MyDeque deque = new MyDeque(10);
    static int arrivalCounter = 0;
    static int processedNormal = 0, processedPriority = 0;

    // ---------- إدخال آمن ----------
    static int readInt(String msg) {
        while (true) {
            System.out.print(msg);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("  Invalid number, try again.");
            }
        }
    }

    static String readText(String msg) {
        while (true) {
            System.out.print(msg);
            String s = sc.nextLine().trim();
            if (!s.isEmpty()) {
                return s;
            }
            System.out.println("  This field cannot be empty.");
        }
    }

    static boolean idExists(int id) {
        return normalQ.containsId(id) || priorityQ.containsId(id);
    }

    static ServiceRequest readRequest(boolean askPriority) {
        int id;
        while (true) {
            id = readInt("Request ID: ");
            if (id <= 0) {
                System.out.println("  ID must be positive.");
            } else if (idExists(id)) {
                System.out.println("  ID already exists in the queues.");
            } else {
                break;
            }
        }
        String name = readText("Student Name: ");
        String type = readText("Service Type: ");
        int p = 2;
        if (askPriority) {
            do {
                p = readInt("Priority (1 = highest ... 5 = lowest): ");
                if (p < 1 || p > 5) {
                    System.out.println("  Priority must be between 1 and 5.");
                }
            } while (p < 1 || p > 5);
        }
        String desc = readText("Description: ");
        ServiceRequest r = new ServiceRequest(id, name, type, p, desc);
        r.setArrivalOrder(++arrivalCounter);
        return r;
    }

    static void log(int type, ServiceRequest r) {
        if (!history.push(new Operation(type, r))) {
            System.out.println("  Warning: history is full, operation not logged.");
        }
    }

    // ---------- العمليات ----------
    static void addNormal() {
        ServiceRequest r = readRequest(false);
        normalQ.enqueue(r);
        log(Operation.ADD_NORMAL, r);
        System.out.println("  Added: " + r);
    }

    static void processNormal() {
        ServiceRequest r = normalQ.dequeue();
        if (r == null) {
            System.out.println("  No normal requests to process.");
            return;
        }
        processedNormal++;
        log(Operation.PROCESS_NORMAL, r);
        System.out.println("  Processed: " + r);
        System.out.println("  Next: " + (normalQ.peek() == null ? "none" : normalQ.peek()));
    }

    static void addPriority() {
        ServiceRequest r = readRequest(true);
        priorityQ.insert(r);
        log(Operation.ADD_PRIORITY, r);
        System.out.println("  Added: " + r);
    }

    static void processPriority() {
        ServiceRequest r = priorityQ.extractNext();
        if (r == null) {
            System.out.println("  No priority requests to process.");
            return;
        }
        processedPriority++;
        log(Operation.PROCESS_PRIORITY, r);
        System.out.println("  Processed: " + r);
        System.out.println("  Next: " + (priorityQ.peek() == null ? "none" : priorityQ.peek()));
    }

    static void undo() {
        Operation op = history.pop();
        if (op == null) {
            System.out.println("  Nothing to undo (history is empty).");
            return;
        }
        ServiceRequest r = op.getRequest();
        switch (op.getType()) {
            case Operation.ADD_NORMAL:
                normalQ.removeLast();
                break;
            case Operation.PROCESS_NORMAL:
                normalQ.addFirst(r);
                processedNormal--;
                break;
            case Operation.ADD_PRIORITY:
                priorityQ.removeById(r.getRequestId());
                break;
            case Operation.PROCESS_PRIORITY:
                priorityQ.insert(r);
                processedPriority--;
                break;
        }
        System.out.println("  Undone: " + op);
    }

    static void displayLast() {
        Operation op = history.peek();
        System.out.println(op == null ? "  No operations yet." : "  Last operation: " + op);
    }

    static void stats() {
        System.out.println("  Normal requests waiting   : " + normalQ.size());
        System.out.println("  Priority requests waiting : " + priorityQ.size());
        System.out.println("  Deque size                : " + deque.size());
        System.out.println("  Operations in history     : " + history.size());
        System.out.println("  Processed (normal/priority): " + processedNormal + "/" + processedPriority);
    }

    // ---------- قائمة Deque ----------
    static void dequeMenu() {
        while (true) {
            System.out.println("\n--- DEQUE MENU ---");
            System.out.println("1. Add Front   2. Add Rear   3. Remove Front   4. Remove Rear");
            System.out.println("5. Show Front & Rear   6. Display All   7. Size   0. Back");
            int c = readInt("Choose: ");
            ServiceRequest r;
            switch (c) {
                case 1:
                case 2:
                    if (deque.isFull()) {
                        System.out.println("  Deque is full.");
                        break;
                    }
                    r = readRequest(true);
                    if (c == 1) {
                        deque.addFront(r);
                    } else {
                        deque.addRear(r);
                    }
                    System.out.println("  Added.");
                    break;
                case 3:
                    r = deque.removeFront();
                    System.out.println(r == null ? "  Deque is empty." : "  Removed front: " + r);
                    break;
                case 4:
                    r = deque.removeRear();
                    System.out.println(r == null ? "  Deque is empty." : "  Removed rear: " + r);
                    break;
                case 5:
                    if (deque.isEmpty()) {
                        System.out.println("  Deque is empty.");
                    } else {
                        System.out.println("  Front: " + deque.peekFront());
                        System.out.println("  Rear : " + deque.peekRear());
                    }
                    break;
                case 6:
                    deque.display();
                    break;
                case 7:
                    System.out.println("  Size: " + deque.size() + " (empty? " + deque.isEmpty() + ")");
                    break;
                case 0:
                    return;
                default:
                    System.out.println("  Invalid choice.");
            }
        }
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n======= CAMPUS SERVICE CENTER =======");
            System.out.println("1. Add New Normal Request");
            System.out.println("2. Process Normal Request");
            System.out.println("3. Display Normal Requests");
            System.out.println("4. Add Priority Request");
            System.out.println("5. Process Priority Request");
            System.out.println("6. Manage Deque");
            System.out.println("7. Undo Last Operation");
            System.out.println("8. Display Last Operation");
            System.out.println("9. Display System Statistics");
            System.out.println("0. Exit");
            int c = readInt("Choose: ");
            switch (c) {
                case 1:
                    addNormal();
                    break;
                case 2:
                    processNormal();
                    break;
                case 3:
                    System.out.println("Normal requests (" + normalQ.size() + "):");
                    normalQ.display();
                    System.out.println("Priority requests (" + priorityQ.size() + ") [1 = highest]:");
                    priorityQ.display();
                    break;
                case 4:
                    addPriority();
                    break;
                case 5:
                    processPriority();
                    break;
                case 6:
                    dequeMenu();
                    break;
                case 7:
                    undo();
                    break;
                case 8:
                    displayLast();
                    break;
                case 9:
                    stats();
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("  Invalid choice, try again.");
            }
        }
    }
}
