package autoservis;

public class Motocikl extends Vozilo {

    private int kubikaza; 

    public Motocikl(String registracija, String marka, String model, int godiste,
                    int kilometraza, Vlasnik vlasnik, int kubikaza) {
        super(registracija, marka, model, godiste, kilometraza, vlasnik);
        setKubikaza(kubikaza);
    }

    @Override
    public double cenaSataRada() {
        if (kubikaza > 600) {
            return 2500; 
        }
        return 2000;     //
    }

    @Override
    public String getTip() {
        return "Motocikl";
    }

    public int getKubikaza() {
        return kubikaza;
    }

    public void setKubikaza(int kubikaza) {
        if (kubikaza < 50 || kubikaza > 2500) {
            throw new IllegalArgumentException("Kubikaza mora biti od 50 do 2500 cm3.");
        }
        this.kubikaza = kubikaza;
    }

    @Override
    public String toString() {
        return super.toString() + ", " + kubikaza + " cm3";
    }
}