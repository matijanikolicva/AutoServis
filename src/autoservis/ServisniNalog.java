package autoservis;

public class ServisniNalog implements Naplativo, Comparable<ServisniNalog> {

  
    private static int brojac = 1;

    private int broj;
    private Vozilo vozilo;      
    private String opis;      
    private double satiRada;
    private double cenaDelova;   
    private boolean zavrsen;

    public ServisniNalog(Vozilo vozilo, String opis, double satiRada, double cenaDelova) {
        setVozilo(vozilo);
        setOpis(opis);
        setSatiRada(satiRada);
        setCenaDelova(cenaDelova);
        this.zavrsen = false;        
        this.broj = brojac;
        brojac++;
    }

   

    public double izracunajCenu() {
       
       
        return satiRada * vozilo.cenaSataRada() + cenaDelova;
    }

 
    public int compareTo(ServisniNalog drugi) {
     
        return Double.compare(this.izracunajCenu(), drugi.izracunajCenu());
    }

  
    public boolean zavrsi() {
        if (zavrsen) {
            return false;
        }
        zavrsen = true;
        return true;
    }



    public int getBroj() {
        return broj;
    }

    public boolean isZavrsen() {
        return zavrsen;
    }

    public Vozilo getVozilo() {
        return vozilo;
    }

    public void setVozilo(Vozilo vozilo) {
        if (vozilo == null) {
            throw new IllegalArgumentException("Nalog mora imati vozilo.");
        }
        this.vozilo = vozilo;
    }

    public String getOpis() {
        return opis;
    }

    public void setOpis(String opis) {
        if (opis == null || opis.trim().isEmpty()) {
            throw new IllegalArgumentException("Opis radova ne sme biti prazan.");
        }
        this.opis = opis.trim();
    }

    public double getSatiRada() {
        return satiRada;
    }

    public void setSatiRada(double satiRada) {
        if (satiRada <= 0 || satiRada > 200) {
            throw new IllegalArgumentException("Broj sati rada mora biti izmedju 0 i 200.");
        }
        this.satiRada = satiRada;
    }

    public double getCenaDelova() {
        return cenaDelova;
    }

    public void setCenaDelova(double cenaDelova) {
        if (cenaDelova < 0) {
            throw new IllegalArgumentException("Cena delova ne sme biti negativna.");
        }
        this.cenaDelova = cenaDelova;
    }

    @Override
    public String toString() {
        String status;
        if (zavrsen) {
            status = "ZAVRSEN";
        } else {
            status = "OTVOREN";
        }
        return String.format("Nalog #%d [%s] %s %s (%s) - %s, %.1f h, delovi %.2f din, UKUPNO %.2f din",
                broj, status, vozilo.getMarka(), vozilo.getModel(), vozilo.getRegistracija(),
                opis, satiRada, cenaDelova, izracunajCenu());
    }
}