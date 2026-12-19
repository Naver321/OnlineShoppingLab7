
public class OnlineShoppingSystem {

    public static void main(String[] args) {

        OrderProcessor processor = new OrderProcessor();
        OrderLogger logger = new OrderLogger();

        Thread worker1 = new Thread(() -> {

            processor.processOrder(101);
            logger.log("Order 101 completed");

        }, "Worker 1");

        Thread worker2 = new Thread(() -> {

            processor.processOrder(102);
            logger.log("Order 102 completed");

        }, "Worker 2");

        Thread worker3 = new Thread(() -> {

            processor.processOrder(103);
            logger.log("Order 103 completed");

        }, "Worker 3");

        worker1.start();
        worker2.start();
        worker3.start();

    }
}

