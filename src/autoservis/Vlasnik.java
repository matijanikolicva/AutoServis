package autoservis;

public class Vlasnik {

    private String ime;
    private String prezime;
    private String telefon;

    public Vlasnik(String ime, String prezime, String telefon) {
    
        setIme(ime);
        setPrezime(prezime);
        setTelefon(telefon);
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        if (ime == null || ime.trim().isEmpty()) {
            throw new IllegalArgumentException("Ime ne sme biti prazno.");
        }
        this.ime = ime.trim();
    }

    public String getPrezime() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        if (prezime == null || prezime.trim().isEmpty()) {
            throw new IllegalArgumentException("Prezime ne sme biti prazno.");
        }
        this.prezime = prezime.trim();
    }

    public String getTelefon() {
        return telefon;
    }

    public void setTelefon(String telefon) {
        if (telefon == null || telefon.length() < 6 || telefon.length() > 10) {
            throw new IllegalArgumentException("Telefon mora imati od 6 do 10 cifara.");
        }
        for (int i = 0; i < telefon.length(); i++) {
            if (!Character.isDigit(telefon.charAt(i))) {
                throw new IllegalArgumentException("Telefon sme da sadrzi samo cifre.");
            }
        }
        this.telefon = telefon;
    }

    @Override
    public String toString() {
        return ime + " " + prezime + " (tel. " + telefon + ")";
    }
}