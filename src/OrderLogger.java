

import java.io.FileWriter;
import java.io.IOException;

public class OrderLogger {

    public synchronized void log(String message) {

        try {

            FileWriter writer = new FileWriter(
                "C:/Users/ADMIN/Desktop/OnlineShoppingLab7/orders.txt",
                true
            );

            writer.write(message + "\n");
            writer.close();

            System.out.println("Log Saved: " + message);

        } catch (IOException e) {

            System.out.println("Error: " + e.getMessage());

        }
    }
}
