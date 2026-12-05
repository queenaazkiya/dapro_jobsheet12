package dapro_jobsheet12;

import java.util.Scanner;

public class RecapLaundry23 {
    static Scanner input = new Scanner(System.in);

    static void inputData (int[][] data, String[] services, String[] days) {
        System.out.println("=== Enter Laundry Weight (kg) ===");
        for (int i = 0; i < services.length; i++) {
            System.out.println("Service: " + services[i]);
            for (int j = 0; j < days.length; j++) {
                System.out.printf("  %s: ", days[j]);
                data[i][j] = input.nextInt();
            }
        }
    }
    static void tampilkanTabel(int[][] data, String[] services, int[] prices, String[] days) {
        System.out.println("\n=== Laundry Weight Recap Table ===");
        System.out.printf("%-15s %-12s", "Service", "Price/kg");
        for (String day : days) {
            System.out.printf("%-8s", day);
        }
        System.out.println();
        System.out.println("-".repeat(27 + days.length * 8));

        for (int i = 0; i < services.length; i++) {
            System.out.printf("%-15s Rp%,-10d", services[i], prices[i]);
            for (int j = 0; j < days.length; j++) {
                System.out.printf("%-8d", data[i][j]);
            }
            System.out.println();
        }
    }
    public static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }
    public static void layananTertinggi(int[][] data, String[] services) {
        int maxIndex = 0;
        int maxWeight = totalPerLayanan(data, 0);

        for (int i = 1; i < services.length; i++) {
            int currentWeight = totalPerLayanan(data, i);
            if (currentWeight > maxWeight) {
                maxWeight = currentWeight;
                maxIndex = i;
            }
        }
        System.out.printf("\nService with Highest Weight: %s (%d kg)%n", services[maxIndex], maxWeight);
    }
    public static int hariTersibuk(int[][] data) {
        int maxDayIndex = 0;
        int maxDayWeight = 0;
        int numDays = data[0].length;

        for (int j = 0; j < numDays; j++) {
            int dailyTotal = 0;
            for (int i = 0; i < data.length; i++) {
                dailyTotal += data[i][j];
            }
            if (dailyTotal > maxDayWeight) {
                maxDayWeight = dailyTotal;
                maxDayIndex = j;
            }
        }
        return maxDayIndex;
    }
    public static void hitungPendapatan(int[][] data, String[] services, int[] prices) {
        long totalPendapatan = 0;

        System.out.println("\n=== Revenue Recap ===");
        for (int i = 0; i < services.length; i++) {
            int totalWeight = totalPerLayanan(data, i);
            long subtotal = (long) totalWeight * prices[i];
            totalPendapatan += subtotal;
            System.out.printf("%-15s: %3d kg x Rp%,-6d = Rp%,d%n",
                    services[i], totalWeight, prices[i], subtotal);
        }
        System.out.println("----------------------------------------------");
        System.out.printf("Total Revenue (6 Days): Rp%,d%n", totalPendapatan);
    }
    public static void main(String[] args) {
        String[] services = {"Wash & Dry", "Wash & Iron", "Iron Only", "Express"};
        int[] prices = {6000, 8000, 5000, 12000};
        String[] days = {"Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};

        int[][] data = new int[services.length][days.length];
        // 1. Input weights
        inputData(data, services, days);
        // 2. Display table
        tampilkanTabel(data, services, prices, days);
        // 3. Display total weight per service
        System.out.println("\n=== Total Weight per Service ===");
        for (int i = 0; i < services.length; i++) {
            System.out.printf("%-15s: %d kg%n", services[i], totalPerLayanan(data, i));
        }
        // 4. Highest weight service
        layananTertinggi(data, services);
        // 5. Busiest day
        int idxHari = hariTersibuk(data);
        System.out.printf("Busiest Day                : %s (Index %d)%n", days[idxHari], idxHari);
        // 6. Revenue recap
        hitungPendapatan(data, services, prices);
    }
}
