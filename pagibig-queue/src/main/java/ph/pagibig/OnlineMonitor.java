package ph.pagibig;
import java.time.LocalTime;
import java.util.concurrent.atomic.AtomicBoolean;

public class OnlineMonitor implements Runnable {
    private final QueueManager queueManager;
    private final AtomicBoolean running = new AtomicBoolean(false);
    private Thread worker;
    public OnlineMonitor() { this.queueManager = QueueManager.getInstance(); }
    public void start() {
        if (running.compareAndSet(false, true)) {
            worker = new Thread(this, "OnlineMonitor");
            worker.setDaemon(true);
            worker.start();
        }
    }
    public void stop() { running.set(false); if (worker!=null) worker.interrupt(); }
    @Override public void run() {
        while (running.get()) {
            int current = queueManager.getCurrentNumber();
            System.out.printf("[%s] OnlineMonitor - Current queue number: %d%n", LocalTime.now(), current);
            try { Thread.sleep(1500); } catch (InterruptedException e) { break; }
        }
    }
}
