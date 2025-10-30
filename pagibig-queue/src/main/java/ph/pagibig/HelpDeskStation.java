package ph.pagibig;
public class HelpDeskStation {
    private final String id;
    private final QueueManager queueManager;
    public HelpDeskStation(String id) {
        this.id = id;
        this.queueManager = QueueManager.getInstance();
    }
    public String getId() { return id; }
    public int callNext() {
        int next = queueManager.nextNumber();
        System.out.printf("Station %s called number %d%n", id, next);
        return next;
    }
    public void resetQueue(int number) {
        queueManager.resetTo(number);
        System.out.printf("Station %s reset central queue to %d%n", id, number);
    }
}
