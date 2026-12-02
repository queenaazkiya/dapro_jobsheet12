package dapro_jobsheet12;

import java.util.Scanner;

public class HitungBalok23 {
    static int calculateArea(int lgt, int wdt) {
        int area = lgt * wdt;
        return area;
    }
    static int calculateVolume(int height, int a, int b) {
        int volume = calculateArea(a, b) * height;
        return volume;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int p, l, t, L, vol;

        System.out.print("Enter Length: ");
        p = input.nextInt();
        System.out.print("Enter Width: ");
        l = input.nextInt();
        System.out.print("Enter Height: ");
        t = input.nextInt();

        L = calculateArea(p, l);
        System.out.println("The area of rectangle is " + L);
        vol = calculateVolume(t, p, l);
        System.out.println("The volume of cuboid is " + vol);
        input.close();
    }
}
