package kitchen.app;

import kitchen.model.*;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        DaySales sales = new DaySales();

        Counter[] counters = {
            new DineInCounter(
                new String[]{"Pizza", "Soup", "Sushi", "Pasta"}, sales),
            new OnlineCounter(
                new String[]{"Soup", "Pasta", "Burger", "Pizza"}, sales)
        };

        Thread[] threads = new Thread[counters.length];

        for (int i = 0; i < counters.length; i++) {
            threads[i] = new Thread(counters[i], counters[i].getName());
            threads[i].start();
        }

        for (Thread t : threads) {
            t.join();
        }

        int rej = 0;

        System.out.println(" Day  Summaary");

        for (Counter c : counters) {
            System.out.println(c.getName() + ":" + c.getBills()
                    + " bill(s)," + c.getRejected()
                    + " rej, Rs." + c.getAmount());
            rej += c.getRejected();
        }

        System.out.println("Total bills:" + sales.getBillCount());
        System.out.println("Rejected:" + rej);
        System.out.println("Day total: Rs. " + sales.getTotal());
    }
}
