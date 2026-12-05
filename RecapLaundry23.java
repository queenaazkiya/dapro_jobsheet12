package dapro_jobsheet12;

import java.util.Scanner;

public class RecapLaundry23 {
    static Scanner input = new Scanner(System.in);

    static void inputData (int[][] data, String[] services, String[] days) {
        System.out.println("\n=== Enter Laundry Weight (kg) ===");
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
        // [MODIFIED 1]: Input service and day dimensions dynamically
        System.out.print("Enter number of services: ");
        int numServices = input.nextInt();
        System.out.print("Enter number of days    : ");
        int numDays = input.nextInt();
        input.nextLine(); // Clear buffer

        // [MODIFIED 2]: Allocate arrays dynamically instead of hardcoding
        String[] services = new String[numServices];
        int[] prices = new int[numServices];
        String[] days = new String[numDays];
        int[][] data = new int[numServices][numDays];

        // [MODIFIED 3]: Automatically generate Day 1, Day 2, ..., Day N
        for (int j = 0; j < numDays; j++) {
            days[j] = "Day " + (j + 1);
        }

        // [MODIFIED 4]: Prompt user for custom service names and prices
        System.out.println("\n=== Service Details Setup ===");
        for (int i = 0; i < numServices; i++) {
            System.out.print("Name for service " + (i + 1) + ": ");
            services[i] = input.nextLine();
            System.out.print("Price per kg for " + services[i] + ": ");
            prices[i] = input.nextInt();
            input.nextLine(); // Clear buffer
        }

        // --- Execution (Method calls remain identical) ---
        inputData(data, services, days);
        tampilkanTabel(data, services, prices, days);

        System.out.println("\n=== Total Weight per Service ===");
        for (int i = 0; i < services.length; i++) {
            System.out.printf("%-18s: %d kg%n", services[i], totalPerLayanan(data, i));
        }

        layananTertinggi(data, services);

        int idxHari = hariTersibuk(data);
        System.out.printf("Busiest Day                : %s (Index %d)%n", days[idxHari], idxHari);

        hitungPendapatan(data, services, prices);
    }
}