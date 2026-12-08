package autoservis;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        // privremena proba klase ServisniNalog
        Vlasnik marko = new Vlasnik("Marko", "Markovic", "0641234567");
        Vlasnik jovan = new Vlasnik("Jovan", "Jovanovic", "0659876543");

        Vozilo mazda = new Automobil("VA123AB", "Mazda", "2", 2004, 250000, marko, "dizel", 5);
        Vozilo yamaha = new Motocikl("VA456CD", "Yamaha", "MT-07", 2019, 18000, jovan, 689);
        Vozilo man = new Kamion("BG789EF", "MAN", "TGX", 2015, 640000, jovan, 3, 18);

        List<ServisniNalog> nalozi = new ArrayList<>();
        nalozi.add(new ServisniNalog(mazda, "zamena zupcastog kaisa", 3, 15000));
        nalozi.add(new ServisniNalog(yamaha, "mali servis", 1.5, 6000));
        nalozi.add(new ServisniNalog(man, "zamena kocionih plocica", 4, 32000));

        nalozi.get(0).zavrsi();

        System.out.println("=== Svi nalozi ===");
        for (ServisniNalog n : nalozi) {
            System.out.println(n);
        }

        Collections.sort(nalozi); // koristi compareTo (po ceni)

        System.out.println("\n=== Sortirano po ceni ===");
        for (ServisniNalog n : nalozi) {
            System.out.println(n);
        }

        // promenljiva tipa INTERFEJSA
        Naplativo nesto = nalozi.get(0);
        System.out.println("\nNajjeftiniji nalog kosta: " + nesto.izracunajCenu() + " din");
    }
}