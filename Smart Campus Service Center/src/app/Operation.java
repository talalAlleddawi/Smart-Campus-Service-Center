package app;


public class Operation {

    public static final int ADD_NORMAL = 1, PROCESS_NORMAL = 2,
            ADD_PRIORITY = 3, PROCESS_PRIORITY = 4;
    private int type;
    private ServiceRequest request;

    public Operation(int type, ServiceRequest request) {
        this.type = type;
        this.request = request;
    }

    public int getType() {
        return type;
    }

    public ServiceRequest getRequest() {
        return request;
    }

    public String typeName() {
        switch (type) {
            case ADD_NORMAL:
                return "Add Normal Request";
            case PROCESS_NORMAL:
                return "Process Normal Request";
            case ADD_PRIORITY:
                return "Add Priority Request";
            case PROCESS_PRIORITY:
                return "Process Priority Request";
            default:
                return "Unknown";
        }
    }

    @Override
    public String toString() {
        return typeName() + " -> " + request;
    }
}
