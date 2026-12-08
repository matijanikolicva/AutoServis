package autoservis;

public class Main {

    public static void main(String[] args) {
        // privremena proba klase Vlasnik
        Vlasnik v1 = new Vlasnik("Marko", "Markovic", "0641234567");
        System.out.println(v1);

        try {
            Vlasnik v2 = new Vlasnik("Petar", "Petrovic", "064-123");
            System.out.println(v2);
        } catch (IllegalArgumentException e) {
            System.out.println("Greska: " + e.getMessage());
        }
    }
}