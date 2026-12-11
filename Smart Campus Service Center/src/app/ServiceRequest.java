package app;


public class ServiceRequest {

    private int requestId;
    private String studentName;
    private String serviceType;
    private int priority;
    private String description;
    private int arrivalOrder; // رقم الوصول: يُستخدم لكسر التعادل في الأولوية (FIFO)

    public ServiceRequest(int requestId, String studentName, String serviceType,
            int priority, String description) {
        this.requestId = requestId;
        this.studentName = studentName;
        this.serviceType = serviceType;
        this.priority = priority;
        this.description = description;
    }

    public int getRequestId() {
        return requestId;
    }

    public void setRequestId(int requestId) {
        this.requestId = requestId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getServiceType() {
        return serviceType;
    }

    public void setServiceType(String serviceType) {
        this.serviceType = serviceType;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getArrivalOrder() {
        return arrivalOrder;
    }

    public void setArrivalOrder(int arrivalOrder) {
        this.arrivalOrder = arrivalOrder;
    }

    @Override
    public String toString() {
        return "[ID: " + requestId + " | Student: " + studentName + " | Service: " + serviceType
                + " | Priority: " + priority + " | Desc: " + description + "]";
    }
}
