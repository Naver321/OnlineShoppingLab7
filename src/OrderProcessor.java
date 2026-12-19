
import java.util.concurrent.locks.ReentrantLock;

public class OrderProcessor {

    private ReentrantLock lock = new ReentrantLock();

    public void processOrder(int orderId) {

        lock.lock();

        try {

            System.out.println(
                Thread.currentThread().getName()
                + " is processing Order " + orderId
            );

            Thread.sleep(1000);

            System.out.println(
                "Order " + orderId + " completed!"
            );

        } catch (Exception e) {

            System.out.println(e);

        } finally {

            lock.unlock();

        }
    }
}
