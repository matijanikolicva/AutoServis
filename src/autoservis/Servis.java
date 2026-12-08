package autoservis;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Servis {

    private String naziv;
    private List<Vozilo> vozila; 
    private List<ServisniNalog> nalozi;

    public Servis(String naziv) {
        setNaziv(naziv);
        vozila = new ArrayList<>();
        nalozi = new ArrayList<>();
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        if (naziv == null || naziv.trim().isEmpty()) {
            throw new IllegalArgumentException("Naziv servisa ne sme biti prazan.");
        }
        this.naziv = naziv.trim();
    }

    // =================== VOZILA ===================

    public void dodajVozilo(Vozilo vozilo) {
        if (vozilo == null) {
            throw new IllegalArgumentException("Vozilo ne sme biti prazno.");
        }
        if (pronadjiVozilo(vozilo.getRegistracija()) != null) {
            throw new IllegalArgumentException("Vozilo sa registracijom "
                    + vozilo.getRegistracija() + " vec postoji.");
        }
        vozila.add(vozilo);
    }

   
    public Vozilo pronadjiVozilo(String registracija) {
        if (registracija == null) {
            return null;
        }
        for (Vozilo v : vozila) {
            if (v.getRegistracija().equalsIgnoreCase(registracija.trim())) {
                return v;
            }
        }
        return null;
    }

  
    public boolean obrisiVozilo(String registracija) {
        Vozilo v = pronadjiVozilo(registracija);
        if (v == null) {
            return false;
        }
        for (ServisniNalog n : nalozi) {
            if (n.getVozilo() == v && !n.isZavrsen()) {
                throw new IllegalArgumentException("Vozilo ima otvoren nalog i ne moze se obrisati.");
            }
        }
        vozila.remove(v);
        return true;
    }

    public void ispisiVozila() {
        if (vozila.isEmpty()) {
            System.out.println("Nema vozila u servisu.");
            return;
        }
      
        for (Vozilo v : vozila) {
            System.out.println(v);
            System.out.println("   cena sata rada: " + v.cenaSataRada() + " din");
        }
    }

 
    public void statistikaVozila() {
        int automobila = 0;
        int dizelasa = 0;
        int motocikala = 0;
        int kamiona = 0;

        for (Vozilo v : vozila) {
            if (v instanceof Automobil) {
                automobila++;
                Automobil a = (Automobil) v;  
                if (a.getGorivo().equals("dizel")) {
                    dizelasa++;
                }
            } else if (v instanceof Motocikl) {
                motocikala++;
            } else if (v instanceof Kamion) {
                kamiona++;
            }
        }

        System.out.println("Ukupno vozila: " + vozila.size());
        System.out.println("  automobila: " + automobila + " (od toga na dizel: " + dizelasa + ")");
        System.out.println("  motocikala: " + motocikala);
        System.out.println("  kamiona:    " + kamiona);
    }

    // =================== NALOZI ===================

    public ServisniNalog otvoriNalog(String registracija, String opis,
                                     double satiRada, double cenaDelova) {
        Vozilo v = pronadjiVozilo(registracija);
        if (v == null) {
            throw new IllegalArgumentException("Ne postoji vozilo sa registracijom " + registracija + ".");
        }
        ServisniNalog nalog = new ServisniNalog(v, opis, satiRada, cenaDelova);
        nalozi.add(nalog);
        return nalog;
    }

    
    public ServisniNalog pronadjiNalog(int broj) {
        for (ServisniNalog n : nalozi) {
            if (n.getBroj() == broj) {
                return n;
            }
        }
        return null;
    }

 
    public boolean zatvoriNalog(int broj) {
        ServisniNalog n = pronadjiNalog(broj);
        if (n == null) {
            throw new IllegalArgumentException("Ne postoji nalog broj " + broj + ".");
        }
        return n.zavrsi();
    }

    public void ispisiNaloge() {
        if (nalozi.isEmpty()) {
            System.out.println("Nema naloga.");
            return;
        }
        for (ServisniNalog n : nalozi) {
            System.out.println(n);
        }
    }

    public void ispisiNalogeSortiranoPoCeni() {
      
        List<ServisniNalog> kopija = new ArrayList<>(nalozi);
        Collections.sort(kopija); 
        for (ServisniNalog n : kopija) {
            System.out.println(n);
        }
    }


    public double ukupnaZarada() {
        double zbir = 0;
        for (ServisniNalog n : nalozi) {
            if (n.isZavrsen()) {
                zbir += n.izracunajCenu();
            }
        }
        return zbir;
    }

   
    public void dodajPrimere() {
        Vlasnik marko = new Vlasnik("Marko", "Markovic", "0641234567");
        Vlasnik jovan = new Vlasnik("Jovan", "Jovanovic", "0659876543");
        Vlasnik ana = new Vlasnik("Ana", "Petrovic", "0631112233");

        dodajVozilo(new Automobil("VA123AB", "Mazda", "2", 2004, 250000, marko, "dizel", 5));
        dodajVozilo(new Automobil("VA777KK", "Skoda", "Octavia", 2018, 120000, ana, "benzin", 5));
        dodajVozilo(new Motocikl("VA456CD", "Yamaha", "MT-07", 2019, 18000, jovan, 689));
        dodajVozilo(new Kamion("BG789EF", "MAN", "TGX", 2015, 640000, jovan, 3, 18));

        otvoriNalog("VA123AB", "zamena zupcastog kaisa", 3, 15000);
        otvoriNalog("VA456CD", "mali servis", 1.5, 6000);
        otvoriNalog("BG789EF", "zamena kocionih plocica", 4, 32000);
        otvoriNalog("VA777KK", "zamena ulja i filtera", 1, 8500);

        zatvoriNalog(1);
        zatvoriNalog(4);
    }
}