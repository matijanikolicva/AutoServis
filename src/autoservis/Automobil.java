package autoservis;

public class Automobil extends Vozilo {

    private String gorivo;   // benzin, dizel, plin ili struja
    private int brojVrata;   // 2 do 5

    public Automobil(String registracija, String marka, String model, int godiste,
                     int kilometraza, Vlasnik vlasnik, String gorivo, int brojVrata) {
        super(registracija, marka, model, godiste, kilometraza, vlasnik); // konstruktor roditelja
        setGorivo(gorivo);
        setBrojVrata(brojVrata);
    }

    @Override
    public double cenaSataRada() {
        if (gorivo.equals("dizel")) {
            return 3300; 
        }
        return 3000;     
    }

    @Override
    public String getTip() {
        return "Automobil";
    }

    public String getGorivo() {
        return gorivo;
    }

    public void setGorivo(String gorivo) {
        if (gorivo == null) {
            throw new IllegalArgumentException("Gorivo mora biti uneto.");
        }
        gorivo = gorivo.trim().toLowerCase();
        if (!gorivo.equals("benzin") && !gorivo.equals("dizel")
                && !gorivo.equals("plin") && !gorivo.equals("struja")) {
            throw new IllegalArgumentException("Gorivo mora biti: benzin, dizel, plin ili struja.");
        }
        this.gorivo = gorivo;
    }

    public int getBrojVrata() {
        return brojVrata;
    }

    public void setBrojVrata(int brojVrata) {
        if (brojVrata < 2 || brojVrata > 5) {
            throw new IllegalArgumentException("Broj vrata mora biti od 2 do 5.");
        }
        this.brojVrata = brojVrata;
    }

    @Override
    public String toString() {
        
        return super.toString() + ", gorivo: " + gorivo + ", vrata: " + brojVrata;
    }
}