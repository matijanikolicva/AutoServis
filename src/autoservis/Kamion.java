package autoservis;

public class Kamion extends Vozilo {

    private int brojOsovina;
    private double nosivost; 

    public Kamion(String registracija, String marka, String model, int godiste,
                  int kilometraza, Vlasnik vlasnik, int brojOsovina, double nosivost) {
        super(registracija, marka, model, godiste, kilometraza, vlasnik);
        setBrojOsovina(brojOsovina);
        setNosivost(nosivost);
    }

    @Override
    public double cenaSataRada() {
        return 4000 + brojOsovina * 500; 
    }

    @Override
    public String getTip() {
        return "Kamion";
    }

    public int getBrojOsovina() {
        return brojOsovina;
    }

    public void setBrojOsovina(int brojOsovina) {
        if (brojOsovina < 2 || brojOsovina > 5) {
            throw new IllegalArgumentException("Broj osovina mora biti od 2 do 5.");
        }
        this.brojOsovina = brojOsovina;
    }

    public double getNosivost() {
        return nosivost;
    }

    public void setNosivost(double nosivost) {
        if (nosivost <= 0 || nosivost > 40) {
            throw new IllegalArgumentException("Nosivost mora biti izmedju 0 i 40 tona.");
        }
        this.nosivost = nosivost;
    }

    @Override
    public String toString() {
        return super.toString() + ", osovina: " + brojOsovina + ", nosivost: " + nosivost + " t";
    }
}