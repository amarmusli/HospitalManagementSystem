package hospital;

public class Patient {

    private int id;
    private String name;
    private int urgency;
    private long arrivalTime;
    private String status;
    private long waitingTime;

    public Patient(int id, String name,
                   int urgency, long arrivalTime) {

        this.id = id;
        this.name = name;
        this.urgency = urgency;
        this.arrivalTime = arrivalTime;
        this.status = "Waiting";
        this.waitingTime = 0;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getUrgency() {
        return urgency;
    }

    public long getArrivalTime() {
        return arrivalTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public long getWaitingTime() {
        return waitingTime;
    }

    public void setWaitingTime(long waitingTime) {
        this.waitingTime = waitingTime;
    }

    @Override
    public String toString() {
        return id + " | " + name +
                " | Priority: " + urgency +
                " | " + status;
    }
}