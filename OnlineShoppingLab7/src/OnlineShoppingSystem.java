
// Online Shopping Order Management System - Lab 7
public class OnlineShoppingSystem {

    public static void main(String[] args) {
    	// Create processor and logger objects shared by all worker threads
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

        // Start threads
        worker1.start();
        worker2.start();
        worker3.start();

        try {

            // Wait for all workers
            worker1.join();
            worker2.join();
            worker3.join();

            System.out.println("All orders completed!");

         // Producer-Consumer demonstration

         OrderQueue queue = new OrderQueue();

         Thread producer = new Thread(() -> {

             for (int i = 1; i <= 5; i++) {
                 queue.produce(i);
             }

         }, "Producer");

         Thread consumer = new Thread(() -> {

             for (int i = 1; i <= 5; i++) {
                 queue.consume();
             }

         }, "Consumer");

         producer.start();
         consumer.start();

         try {
             producer.join();
             consumer.join();
         } catch (InterruptedException e) {
             Thread.currentThread().interrupt();
         }

         System.out.println("Producer-Consumer completed!");

        } catch (InterruptedException e) {

            worker1.interrupt();
            worker2.interrupt();
            worker3.interrupt();

            System.out.println("Main thread interrupted!");

        }
    }
}
