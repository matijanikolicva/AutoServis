package autoservis;

import java.time.Year;

public abstract class Vozilo {

    private String registracija;
    private String marka;
    private String model;
    private int godiste;
    private int kilometraza;
    private Vlasnik vlasnik; // vozilo IMA vlasnika (to nije nasledjivanje)

    public Vozilo(String registracija, String marka, String model,
                  int godiste, int kilometraza, Vlasnik vlasnik) {
        setRegistracija(registracija);
        setMarka(marka);
        setModel(model);
        setGodiste(godiste);
        setKilometraza(kilometraza);
        setVlasnik(vlasnik);
    }


    public abstract double cenaSataRada();

    public abstract String getTip();


    public int starost() {
        return Year.now().getValue() - godiste;
    }



    public String getRegistracija() {
        return registracija;
    }

    public void setRegistracija(String registracija) {
        if (registracija == null || registracija.trim().length() < 5
                || registracija.trim().length() > 10) {
            throw new IllegalArgumentException("Registracija mora imati od 5 do 10 znakova.");
        }
        this.registracija = registracija.trim().toUpperCase();
    }

    public String getMarka() {
        return marka;
    }

    public void setMarka(String marka) {
        if (marka == null || marka.trim().isEmpty()) {
            throw new IllegalArgumentException("Marka ne sme biti prazna.");
        }
        this.marka = marka.trim();
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        if (model == null || model.trim().isEmpty()) {
            throw new IllegalArgumentException("Model ne sme biti prazan.");
        }
        this.model = model.trim();
    }

    public int getGodiste() {
        return godiste;
    }

    public void setGodiste(int godiste) {
        int trenutnaGodina = Year.now().getValue();
        if (godiste < 1950 || godiste > trenutnaGodina) {
            throw new IllegalArgumentException("Godiste mora biti izmedju 1950 i " + trenutnaGodina + ".");
        }
        this.godiste = godiste;
    }

    public int getKilometraza() {
        return kilometraza;
    }

    public void setKilometraza(int kilometraza) {
        if (kilometraza < 0) {
            throw new IllegalArgumentException("Kilometraza ne sme biti negativna.");
        }
        if (kilometraza < this.kilometraza) {
            throw new IllegalArgumentException("Kilometraza ne moze da se smanji.");
        }
        this.kilometraza = kilometraza;
    }

    public Vlasnik getVlasnik() {
        return vlasnik;
    }

    public void setVlasnik(Vlasnik vlasnik) {
        if (vlasnik == null) {
            throw new IllegalArgumentException("Vozilo mora imati vlasnika.");
        }
        this.vlasnik = vlasnik;
    }

    @Override
    public String toString() {
       
        return getTip() + " " + marka + " " + model + " (" + godiste + "), reg. "
                + registracija + ", " + kilometraza + " km, vlasnik: " + vlasnik;
    }
}