package kitchen.app;
import kitchen.model.*;
public class Main {
    public static void main(String[] args)
            throws InterruptedException {

        DaySales sales = new DaySales();

        String[] dineItems = {
            "Pizza", "Soup", "Sushi", "Pasta"
        };
        String[] onlineItems = {
            "Soup", "Pasta", "Burger", "Pizza"
        };
         Counter[] counters = {
            new DineInCounter(dineItems, sales),
            new OnlineCounter(onlineItems, sales)
        };
        Thread[] threads = new Thread[2];

        for (int i = 0; i < counters.length; i++) {

            threads[i] = new Thread(
                counters[i], counters[i].getName()
            );

            threads[i].start();
        }

        for (int i = 0; i < threads.length; i++) {
            threads[i].join();
        }

        int rejected = 0;

        System.out.println("---- Day summary ----");

        for (int i = 0; i < counters.length; i++) {

            System.out.println(
                counters[i].getName() + ": "
                + counters[i].getBills() + " bill(s), "
                + counters[i].getRejected() + " rejected, Rs. "
                + counters[i].getAmount()
            );

            rejected += counters[i].getRejected();
        }

        System.out.println("Total bills: " + sales.getBillCount());
        System.out.println("Rejected: " + rejected);
        System.out.println("Day total: Rs. " + sales.getTotal());
    }
}