package dapro_jobsheet12;

import java.util.Scanner;

public class Cafe23 {
    public static void Menu(String customerName, boolean isMember) {
        System.out.println("Welcome, " + customerName + "!");

        if (isMember) {
            System.out.println("You are a member, get a 10% discount on every purchase!");
        }
        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Black Coffee - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("===========================");
        System.out.println("Please choose the menu you would like.");
    }
    public static int hitungTotalHarga23(int menuChoice, int itemQuantity) {
        int[] itemPrices = {15000, 20000, 22000, 12000, 10000, 18000};

        int totalPrice = itemPrices[menuChoice - 1] * itemQuantity;
        return totalPrice;
    }
     public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Menu("Andi", true);

        System.out.print("\nEnter the menu number you would like to order: ");
        int menuChoice = input.nextInt();

        System.out.print("Enter the number of items you wish to order: ");
        int itemQuantity = input.nextInt();

        int totalPayment = hitungTotalHarga23(menuChoice, itemQuantity);

        System.out.println("Total price for your order: Rp " + totalPayment);

        input.close();
    }
}
