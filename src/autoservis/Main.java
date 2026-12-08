package autoservis;

public class Main {

    public static void main(String[] args) {
        // privremena proba klase Servis
        Servis servis = new Servis("Auto servis Valjevo");
        servis.dodajPrimere();

        System.out.println("=== Vozila ===");
        servis.ispisiVozila();

        System.out.println("\n=== Nalozi ===");
        servis.ispisiNaloge();

        System.out.println("\n=== Nalozi sortirani po ceni ===");
        servis.ispisiNalogeSortiranoPoCeni();

        System.out.println("\n=== Statistika ===");
        servis.statistikaVozila();

        System.out.println("\nUkupna zarada (zavrseni nalozi): " + servis.ukupnaZarada() + " din");

        // probe gresaka
        try {
            servis.dodajVozilo(new Motocikl("va123ab", "Honda", "CBR", 2010, 30000,
                    new Vlasnik("Pera", "Peric", "0601234567"), 600));
        } catch (IllegalArgumentException e) {
            System.out.println("Greska: " + e.getMessage());
        }

        try {
            servis.obrisiVozilo("BG789EF");
        } catch (IllegalArgumentException e) {
            System.out.println("Greska: " + e.getMessage());
        }

        System.out.println("Ponovno zatvaranje naloga 1 uspelo? " + servis.zatvoriNalog(1));
    }
}