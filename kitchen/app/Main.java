package kitchen.app;
import kitchen.model.*;
public class Main {
    public static void main(String[] args) {
        DaySales sales = new DaySales();
        String[] dineItems = {"Pizza", "Soup", "Sushi", "Pasta"};
        String[] onlineItems = {"Soup", "Pasta", "Burger", "Pizza"};
        Counter[] counters = new Counter[2];
        try {
            for (int i = 0; i < threads.length; i++) {
                threads[i].join();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }
        System.out.println("---- Day summary ----");
        System.out.println("Total bills: " + sales.getBillCount());
        System.out.println("Day total: Rs. " + sales.getTotal());
    }
}