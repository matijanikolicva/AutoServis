package autoservis;

import java.util.Scanner;

public class Main {

    static Scanner myInput = new Scanner(System.in);
    static Servis servis = new Servis("Auto servis Valjevo");

    public static void main(String[] args) {
        servis.dodajPrimere(); // da program ne krene prazan

        int izbor;
        do {
            ispisiMeni();
            izbor = ucitajCeoBroj("Izaberite opciju: ");

            // svaka greska iz settera ili iz klase Servis zavrsi ovde,
            // ispise se poruka, a program nastavlja da radi
            try {
                switch (izbor) {
                    case 1:
                        servis.ispisiVozila();
                        break;
                    case 2:
                        dodajVozilo();
                        break;
                    case 3:
                        obrisiVozilo();
                        break;
                    case 4:
                        servis.ispisiNaloge();
                        break;
                    case 5:
                        otvoriNalog();
                        break;
                    case 6:
                        zatvoriNalog();
                        break;
                    case 7:
                        servis.ispisiNalogeSortiranoPoCeni();
                        break;
                    case 8:
                        servis.statistikaVozila();
                        break;
                    case 9:
                        System.out.printf("Ukupna zarada (zavrseni nalozi): %.2f din%n", servis.ukupnaZarada());
                        break;
                    case 0:
                        System.out.println("Dovidjenja!");
                        break;
                    default:
                        System.out.println("Nepostojeca opcija.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Greska: " + e.getMessage());
            }
        } while (izbor != 0);
    }

    static void ispisiMeni() {
        System.out.println();
        System.out.println("===== " + servis.getNaziv() + " =====");
        System.out.println("1. Prikazi sva vozila");
        System.out.println("2. Dodaj vozilo");
        System.out.println("3. Obrisi vozilo");
        System.out.println("4. Prikazi sve naloge");
        System.out.println("5. Otvori servisni nalog");
        System.out.println("6. Zatvori servisni nalog");
        System.out.println("7. Nalozi sortirani po ceni");
        System.out.println("8. Statistika vozila");
        System.out.println("9. Ukupna zarada");
        System.out.println("0. Izlaz");
    }

    // =================== OPCIJE MENIJA ===================

    static void dodajVozilo() {
        System.out.println("Tip vozila: 1 - automobil, 2 - motocikl, 3 - kamion");
        int tip = ucitajCeoBroj("Izbor: ");
        if (tip < 1 || tip > 3) {
            System.out.println("Nepostojeci tip vozila.");
            return;
        }

        // zajednicki podaci za sva vozila
        String registracija = ucitajTekst("Registracija: ");
        String marka = ucitajTekst("Marka: ");
        String model = ucitajTekst("Model: ");
        int godiste = ucitajCeoBroj("Godiste: ");
        int kilometraza = ucitajCeoBroj("Kilometraza: ");

        System.out.println("--- Vlasnik ---");
        String ime = ucitajTekst("Ime: ");
        String prezime = ucitajTekst("Prezime: ");
        String telefon = ucitajTekst("Telefon: ");
        Vlasnik vlasnik = new Vlasnik(ime, prezime, telefon);

        // promenljiva RODITELJSKOG tipa, a objekat konkretnog naslednika
        Vozilo vozilo;
        if (tip == 1) {
            String gorivo = ucitajTekst("Gorivo (benzin/dizel/plin/struja): ");
            int brojVrata = ucitajCeoBroj("Broj vrata: ");
            vozilo = new Automobil(registracija, marka, model, godiste, kilometraza, vlasnik, gorivo, brojVrata);
        } else if (tip == 2) {
            int kubikaza = ucitajCeoBroj("Kubikaza (cm3): ");
            vozilo = new Motocikl(registracija, marka, model, godiste, kilometraza, vlasnik, kubikaza);
        } else {
            int brojOsovina = ucitajCeoBroj("Broj osovina: ");
            double nosivost = ucitajDecimalniBroj("Nosivost (t): ");
            vozilo = new Kamion(registracija, marka, model, godiste, kilometraza, vlasnik, brojOsovina, nosivost);
        }

        servis.dodajVozilo(vozilo);
        System.out.println("Dodato: " + vozilo);
    }

    static void obrisiVozilo() {
        String registracija = ucitajTekst("Registracija vozila za brisanje: ");
        if (servis.obrisiVozilo(registracija)) {
            System.out.println("Vozilo je obrisano.");
        } else {
            System.out.println("Ne postoji vozilo sa tom registracijom.");
        }
    }

    static void otvoriNalog() {
        String registracija = ucitajTekst("Registracija vozila: ");
        String opis = ucitajTekst("Opis radova: ");
        double sati = ucitajDecimalniBroj("Broj sati rada: ");
        double delovi = ucitajDecimalniBroj("Cena delova (din): ");

        ServisniNalog nalog = servis.otvoriNalog(registracija, opis, sati, delovi);
        System.out.println("Otvoren: " + nalog);
    }

    static void zatvoriNalog() {
        int broj = ucitajCeoBroj("Broj naloga: ");
        if (servis.zatvoriNalog(broj)) {
            System.out.println("Nalog je zatvoren.");
        } else {
            System.out.println("Nalog je vec bio zatvoren.");
        }
    }

    // =================== POMOCNE METODE ZA UNOS ===================

    static String ucitajTekst(String poruka) {
        System.out.print(poruka);
        return myInput.nextLine();
    }

    // trazi unos sve dok korisnik ne unese ispravan ceo broj
    static int ucitajCeoBroj(String poruka) {
        while (true) {
            System.out.print(poruka);
            String unos = myInput.nextLine().trim();
            try {
                return Integer.parseInt(unos);
            } catch (NumberFormatException e) {
                System.out.println("Morate uneti ceo broj.");
            }
        }
    }

    // isto, ali za decimalni broj; prihvata i zarez i tacku (2,5 ili 2.5)
    static double ucitajDecimalniBroj(String poruka) {
        while (true) {
            System.out.print(poruka);
            String unos = myInput.nextLine().trim().replace(',', '.');
            try {
                return Double.parseDouble(unos);
            } catch (NumberFormatException e) {
                System.out.println("Morate uneti broj.");
            }
        }
    }
}