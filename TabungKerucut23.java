package dapro_jobsheet12;

import java.util.Scanner;

public class TabungKerucut23 {
    static double calculateAreaCircle(double radius) {
        return Math.PI * radius * radius;
    }
    static double calculateTubeVolume(double radius, double height) {
        return calculateAreaCircle(radius) * height;
    }
    static double calculateSurfaceAreaTube(double radius, double height) {
        return 2 * Math.PI * radius * (radius + height);
    }
    static double calculateConeVolume(double radius, double height) {
        return calculateTubeVolume(radius, height) / 3;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int choice;

        do{
            System.out.println("\n=== CALCULATION MENU ===");
            System.out.println("1. Circle Area");
            System.out.println("2. Tube Volume");
            System.out.println("3. Tube Surface Area");
            System.out.println("4. Cone Volume");
            System.out.println("0. Exit");
            System.out.print("Your Calculation Choice: ");
            choice = input.nextInt();

            double radius, height;

            switch (choice) {
                case 1:
                    System.out.print("Enter Radius: ");
                    radius = input.nextDouble();
                    System.out.println("Circle Area: " + calculateAreaCircle(radius));
                    break;
                case 2:
                    System.out.print("Enter Radius: ");
                    radius = input.nextDouble();
                    System.out.print("Enter Height: ");
                    height = input.nextDouble();
                    System.out.println("Tube Volume: " + calculateTubeVolume(radius, height));
                    break;
                case 3:
                    System.out.print("Enter Radius: ");
                    radius = input.nextDouble();
                    System.out.print("Enter Height: ");
                    height = input.nextDouble();
                    System.out.println("Tube Surface Area: " + calculateSurfaceAreaTube(radius, height));
                    break;
                case 4:
                    System.out.print("Enter Radius: ");
                    radius = input.nextDouble();
                    System.out.print("Enter Height: ");
                    height = input.nextDouble();
                    System.out.println("Cone Volume: " + calculateConeVolume(radius, height));
                    break;
                case 0:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid Choice!");
                    break;
            }
        } while (choice != 0);
         input.close();
    }
}
