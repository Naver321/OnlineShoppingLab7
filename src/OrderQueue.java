
public class OrderQueue {

    private int order;
    private boolean available = false;

    public synchronized void produce(int order) {

        while (available) {
            try {
                wait();
            } catch (Exception e) {
                System.out.println(e);
            }
        }

        this.order = order;
        available = true;

        System.out.println("New Order Added: " + order);

        notify();
    }

    public synchronized void consume() {

        while (!available) {
            try {
                wait();
            } catch (Exception e) {
                System.out.println(e);
            }
        }

        System.out.println("Order Processed: " + order);

        available = false;

        notify();
    }
}
