package dapro_jobsheet12;

public class PengunjungCafe23 {
    static void visitorList(String... visitorName) {
    System.out.println("List of visitor names: ");
        for (int i = 0; i < visitorName.length; i++) {
            System.out.println("- " + visitorName[i]);
        }
    }
    public static void main(String[] args) {
      visitorList("Ali", "Budi", "Citra");
      visitorList("Andi");
      visitorList("Doni", "Eti", "Fahmi", "Galih");
    }
}