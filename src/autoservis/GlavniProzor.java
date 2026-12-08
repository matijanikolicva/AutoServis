package autoservis;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class GlavniProzor extends JFrame {

    private static final long serialVersionUID = 1L; // samo da Eclipse ne prikazuje upozorenje

    private Servis servis; // ista klasa Servis koju koristi i konzolna verzija

    // tabele i njihovi "modeli" (model cuva redove koji se prikazuju u tabeli)
    private DefaultTableModel modelVozila;
    private DefaultTableModel modelNaloga;
    private JTable tabelaVozila;
    private JTable tabelaNaloga;

    private JCheckBox sortirajPoCeni;
    private JLabel labelaZarada;

    public GlavniProzor(Servis servis) {
        this.servis = servis;

        setTitle(servis.getNaziv());
        setSize(1100, 500);
        setLocationRelativeTo(null);                 // prozor na sredini ekrana
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTabbedPane kartice = new JTabbedPane();
        kartice.addTab("Vozila", napraviPanelVozila());
        kartice.addTab("Servisni nalozi", napraviPanelNaloga());

        labelaZarada = new JLabel();
        JPanel donjiPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        donjiPanel.add(labelaZarada);

        setLayout(new BorderLayout());
        add(kartice, BorderLayout.CENTER);
        add(donjiPanel, BorderLayout.SOUTH);

        osveziPrikaz();
    }

    // =================== IZGLED ===================

    private JPanel napraviPanelVozila() {
        String[] kolone = {"Tip", "Registracija", "Marka", "Model", "Godiste",
                           "Kilometraza", "Vlasnik", "Telefon", "Cena sata (din)"};
        modelVozila = new DefaultTableModel(kolone, 0);
        tabelaVozila = new JTable(modelVozila);
        tabelaVozila.setDefaultEditor(Object.class, null); // tabela samo za citanje

        JButton dugmeDodaj = new JButton("Dodaj vozilo");
        JButton dugmeObrisi = new JButton("Obrisi izabrano");
        JButton dugmeStatistika = new JButton("Statistika");

        // sta se desava na klik: e -> metoda()  znaci "kada se klikne, pozovi ovu metodu"
        dugmeDodaj.addActionListener(e -> dodajVozilo());
        dugmeObrisi.addActionListener(e -> obrisiVozilo());
        dugmeStatistika.addActionListener(e -> prikaziStatistiku());

        JPanel dugmad = new JPanel();
        dugmad.add(dugmeDodaj);
        dugmad.add(dugmeObrisi);
        dugmad.add(dugmeStatistika);

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(new JScrollPane(tabelaVozila), BorderLayout.CENTER);
        panel.add(dugmad, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel napraviPanelNaloga() {
        String[] kolone = {"Broj", "Status", "Vozilo", "Opis radova",
                           "Sati", "Delovi (din)", "Ukupno (din)"};
        modelNaloga = new DefaultTableModel(kolone, 0);
        tabelaNaloga = new JTable(modelNaloga);
        tabelaNaloga.setDefaultEditor(Object.class, null);

        JButton dugmeOtvori = new JButton("Otvori nalog");
        JButton dugmeZatvori = new JButton("Zatvori izabrani nalog");
        sortirajPoCeni = new JCheckBox("Sortiraj po ceni");

        dugmeOtvori.addActionListener(e -> otvoriNalog());
        dugmeZatvori.addActionListener(e -> zatvoriNalog());
        sortirajPoCeni.addActionListener(e -> osveziPrikaz());

        JPanel dugmad = new JPanel();
        dugmad.add(dugmeOtvori);
        dugmad.add(dugmeZatvori);
        dugmad.add(sortirajPoCeni);

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(new JScrollPane(tabelaNaloga), BorderLayout.CENTER);
        panel.add(dugmad, BorderLayout.SOUTH);
        return panel;
    }

    // ponovo popunjava obe tabele podacima iz servisa
    private void osveziPrikaz() {
        modelVozila.setRowCount(0); // brisemo stare redove
        for (Vozilo v : servis.getVozila()) {
            // POLIMORFIZAM: getTip() i cenaSataRada() daju razlicit rezultat za svaki tip vozila
            modelVozila.addRow(new Object[] {
                    v.getTip(), v.getRegistracija(), v.getMarka(), v.getModel(),
                    v.getGodiste(), v.getKilometraza(),
                    v.getVlasnik().getIme() + " " + v.getVlasnik().getPrezime(),
                    v.getVlasnik().getTelefon(),
                    String.format("%.0f", v.cenaSataRada())
            });
        }

        modelNaloga.setRowCount(0);
        List<ServisniNalog> nalozi;
        if (sortirajPoCeni.isSelected()) {
            nalozi = servis.getNaloziSortiranoPoCeni();
        } else {
            nalozi = servis.getNalozi();
        }
        for (ServisniNalog n : nalozi) {
            Vozilo v = n.getVozilo();
            String status;
            if (n.isZavrsen()) {
                status = "ZAVRSEN";
            } else {
                status = "OTVOREN";
            }
            modelNaloga.addRow(new Object[] {
                    n.getBroj(), status,
                    v.getMarka() + " " + v.getModel() + " (" + v.getRegistracija() + ")",
                    n.getOpis(), n.getSatiRada(),
                    String.format("%.2f", n.getCenaDelova()),
                    String.format("%.2f", n.izracunajCenu())
            });
        }

        labelaZarada.setText(String.format("Ukupna zarada (zavrseni nalozi): %.2f din", servis.ukupnaZarada()));
    }

    // =================== AKCIJE DUGMADI ===================

    private void dodajVozilo() {
        String[] tipovi = {"Automobil", "Motocikl", "Kamion"};
        int tip = JOptionPane.showOptionDialog(this, "Koji tip vozila dodajete?", "Novo vozilo",
                JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, tipovi, tipovi[0]);
        if (tip == -1) {
            return; // korisnik je zatvorio prozor
        }

        String[] labele;
        if (tip == 0) {
            labele = new String[] {"Registracija", "Marka", "Model", "Godiste", "Kilometraza",
                    "Ime vlasnika", "Prezime vlasnika", "Telefon",
                    "Gorivo (benzin/dizel/plin/struja)", "Broj vrata"};
        } else if (tip == 1) {
            labele = new String[] {"Registracija", "Marka", "Model", "Godiste", "Kilometraza",
                    "Ime vlasnika", "Prezime vlasnika", "Telefon", "Kubikaza (cm3)"};
        } else {
            labele = new String[] {"Registracija", "Marka", "Model", "Godiste", "Kilometraza",
                    "Ime vlasnika", "Prezime vlasnika", "Telefon", "Broj osovina", "Nosivost (t)"};
        }

        String[] p = prikaziFormu("Novo vozilo: " + tipovi[tip], labele);
        if (p == null) {
            return; // korisnik je kliknuo Cancel
        }

        try {
            Vlasnik vlasnik = new Vlasnik(p[5], p[6], p[7]);
            int godiste = ceoBroj(p[3], "Godiste");
            int km = ceoBroj(p[4], "Kilometraza");

            Vozilo vozilo; // promenljiva roditeljskog tipa
            if (tip == 0) {
                vozilo = new Automobil(p[0], p[1], p[2], godiste, km, vlasnik,
                        p[8], ceoBroj(p[9], "Broj vrata"));
            } else if (tip == 1) {
                vozilo = new Motocikl(p[0], p[1], p[2], godiste, km, vlasnik,
                        ceoBroj(p[8], "Kubikaza"));
            } else {
                vozilo = new Kamion(p[0], p[1], p[2], godiste, km, vlasnik,
                        ceoBroj(p[8], "Broj osovina"), decimalniBroj(p[9], "Nosivost"));
            }
            servis.dodajVozilo(vozilo);
            osveziPrikaz();
        } catch (IllegalArgumentException ex) {
            prikaziGresku(ex.getMessage());
        }
    }

    private void obrisiVozilo() {
        int red = tabelaVozila.getSelectedRow();
        if (red == -1) {
            prikaziGresku("Prvo izaberite vozilo u tabeli.");
            return;
        }
        String registracija = (String) modelVozila.getValueAt(red, 1);

        int odgovor = JOptionPane.showConfirmDialog(this,
                "Da li sigurno brisete vozilo " + registracija + "?", "Brisanje",
                JOptionPane.YES_NO_OPTION);
        if (odgovor != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            servis.obrisiVozilo(registracija);
            osveziPrikaz();
        } catch (IllegalArgumentException ex) {
            prikaziGresku(ex.getMessage());
        }
    }

    private void prikaziStatistiku() {
        JOptionPane.showMessageDialog(this, servis.getStatistika(), "Statistika vozila",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void otvoriNalog() {
        String[] labele = {"Registracija vozila", "Opis radova", "Broj sati rada", "Cena delova (din)"};
        String[] p = prikaziFormu("Novi servisni nalog", labele);
        if (p == null) {
            return;
        }
        try {
            servis.otvoriNalog(p[0], p[1], decimalniBroj(p[2], "Broj sati"),
                    decimalniBroj(p[3], "Cena delova"));
            osveziPrikaz();
        } catch (IllegalArgumentException ex) {
            prikaziGresku(ex.getMessage());
        }
    }

    private void zatvoriNalog() {
        int red = tabelaNaloga.getSelectedRow();
        if (red == -1) {
            prikaziGresku("Prvo izaberite nalog u tabeli.");
            return;
        }
        int broj = (Integer) modelNaloga.getValueAt(red, 0);

        if (servis.zatvoriNalog(broj)) {
            osveziPrikaz();
        } else {
            prikaziGresku("Nalog je vec zatvoren.");
        }
    }


    private String[] prikaziFormu(String naslov, String[] labele) {
        JPanel panel = new JPanel(new GridLayout(labele.length, 2, 5, 5));
        JTextField[] polja = new JTextField[labele.length];
        for (int i = 0; i < labele.length; i++) {
            panel.add(new JLabel(labele[i] + ":"));
            polja[i] = new JTextField(15);
            panel.add(polja[i]);
        }

        int odgovor = JOptionPane.showConfirmDialog(this, panel, naslov,
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (odgovor != JOptionPane.OK_OPTION) {
            return null;
        }

        String[] vrednosti = new String[labele.length];
        for (int i = 0; i < polja.length; i++) {
            vrednosti[i] = polja[i].getText();
        }
        return vrednosti;
    }

    private int ceoBroj(String tekst, String nazivPolja) {
        try {
            return Integer.parseInt(tekst.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(nazivPolja + " mora biti ceo broj.");
        }
    }

    private double decimalniBroj(String tekst, String nazivPolja) {
        try {
            return Double.parseDouble(tekst.trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(nazivPolja + " mora biti broj.");
        }
    }

    private void prikaziGresku(String poruka) {
        JOptionPane.showMessageDialog(this, poruka, "Greska", JOptionPane.ERROR_MESSAGE);
    }

    // =================== POKRETANJE ===================

    
    public static void main(String[] args) {
        Servis servis = new Servis("Auto servis Valjevo");
        servis.dodajPrimere();

        GlavniProzor prozor = new GlavniProzor(servis);
        prozor.setVisible(true);
    }
}