package dapro_jobsheet12;

import java.util.Scanner;

public class BankSampah23 {
    private static final Scanner input = new Scanner(System.in);

    static double[] inputSetoran(int n) {
        double[] setoran = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter deposit weight for customer " + (i + 1) + "(kg): ");
            setoran[i] = input.nextDouble();
        }
        return setoran;
    }

    static void tampilSetoran(double[] setoran) {
        System.out.println("\n--- Customer Deposit List ---");
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Customer " + (i + 1) + " deposit weight: " + setoran[i]);
        }
    }

    static double totalSetoran(double[] setoran) {
        double total = 0.0;
        for (double berat : setoran) {
            total += berat;
        }
        return total;
    }

    static double hitungSaldo(double beratKg, double hargaPerKg) {
        return beratKg * hargaPerKg;
    }

    static int nasabahTerbanyak(double[] setoran) {
        if (setoran == null || setoran.length == 0) {
            return -1;
        }
        int maxIndex = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[maxIndex]) {
                maxIndex = i;
            }
        }
        return maxIndex;
    }

    public static void main(String[] args) {
        System.out.print("Enter the number of customers: ");
        int n = input.nextInt();
        while (n <= 0) {
            System.out.print("Enter a number greater than 0: ");
            n = input.nextInt();
        }

        double[] setoran = inputSetoran(n);
        tampilSetoran(setoran);

        double hargaPerKg = 3000;
        for (int i = 0; i < setoran.length; i++) {
            double saldo = hitungSaldo(setoran[i], hargaPerKg);
            System.out.printf("Customer %d balance: Rp%.2f%n", i + 1, saldo);
        }

        System.out.println("Total deposit weight: " + totalSetoran(setoran) + " kg");
        int indexTerbanyak = nasabahTerbanyak(setoran);
        System.out.println("Customer with the largest deposit: " + (indexTerbanyak + 1));
    }
}
