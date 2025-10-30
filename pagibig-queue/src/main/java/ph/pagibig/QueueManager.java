package ph.pagibig;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

public class QueueManager {
    private final AtomicInteger currentNumber;
    private static final QueueManager INSTANCE = new QueueManager();
    private final ReentrantLock resetLock = new ReentrantLock();
    private QueueManager() { this.currentNumber = new AtomicInteger(0); }
    public static QueueManager getInstance() { return INSTANCE; }
    public int getCurrentNumber() { return currentNumber.get(); }
    public int nextNumber() { return currentNumber.incrementAndGet(); }
    public void resetTo(int newNumber) {
        if (newNumber < 0) throw new IllegalArgumentException("newNumber must be >= 0");
        resetLock.lock();
        try { currentNumber.set(newNumber); }
        finally { resetLock.unlock(); }
    }
}
