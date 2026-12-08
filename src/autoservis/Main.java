package autoservis;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // privremena proba naslednika i polimorfizma
        Vlasnik marko = new Vlasnik("Marko", "Markovic", "0641234567");
        Vlasnik jovan = new Vlasnik("Jovan", "Jovanovic", "0659876543");

        List<Vozilo> vozila = new ArrayList<>(); // lista RODITELJSKOG tipa
        vozila.add(new Automobil("VA123AB", "Mazda", "2", 2004, 250000, marko, "dizel", 5));
        vozila.add(new Motocikl("VA456CD", "Yamaha", "MT-07", 2019, 18000, jovan, 689));
        vozila.add(new Kamion("BG789EF", "MAN", "TGX", 2015, 640000, jovan, 3, 18));

        for (Vozilo v : vozila) {
            System.out.println(v); // poziva toString() konkretnog vozila
            System.out.println("   cena sata rada: " + v.cenaSataRada() + " din, starost: "
                    + v.starost() + " god.");
        }

        // proba provere: kilometraza ne sme da se smanji
        try {
            vozila.get(0).setKilometraza(100000);
        } catch (IllegalArgumentException e) {
            System.out.println("Greska: " + e.getMessage());
        }
    }
}