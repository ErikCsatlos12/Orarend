package com.mycompany.orarend;

import java.util.*;

class Ember {

    protected int id;
    protected String nev;

    public Ember(int id, String nev) {
        this.id = id;
        this.nev = nev;
    }

    public String getNev() {
        return nev;
    }

    public int getId() {
        return id;
    }

    public String szerep() {
        return "Ember";
    }
}

class Diak extends Ember {

    private String csoport;

    public Diak(int id, String nev, String csoport) {
        super(id, nev);
        this.csoport = csoport;
    }

    public String getCsoport() {
        return csoport;
    }

    @Override
    public String szerep() {
        return "Diak";
    }
}

class Tanar extends Ember {

    private String szak;

    public Tanar(int id, String nev, String szak) {
        super(id, nev);
        this.szak = szak;
    }

    public String getSzak() {
        return szak;
    }

    @Override
    public String szerep() {
        return "Tanar";
    }
}

class Terem {

    private int id;
    private String nev;
    private static int osszesTerem = 0;

    public Terem(int id, String nev) {
        this.id = id;
        this.nev = nev;
        osszesTerem++;
    }

    public String getNev() {
        return nev;
    }

    public static int getOsszesTerem() {
        return osszesTerem;
    }
}

class Oratipus {

    private String nev;

    public Oratipus(String nev) {
        this.nev = nev;
    }

    public String getNev() {
        return nev;
    }
}

class Ora {

    private String csoport;
    private int nap;
    private int ora;
    private Oratipus tantargy;
    private Tanar tanar;
    private Terem terem;

    public Ora(String csoport, int nap, int ora, Oratipus tantargy, Tanar tanar, Terem terem) {
        this.csoport = csoport;
        this.nap = nap;
        this.ora = ora;
        this.tantargy = tantargy;
        this.tanar = tanar;
        this.terem = terem;
    }

    public String getCsoport() {
        return csoport;
    }

    public int getNap() {
        return nap;
    }

    public int getOra() {
        return ora;
    }

    public Tanar getTanar() {
        return tanar;
    }

    public void kiirOra() {
        System.out.println("Nap " + nap + ", ora " + ora + ": "
                + tantargy.getNev() + " - " + tanar.getNev() + " - " + terem.getNev());
    }
}

class Iskola {

    private ArrayList<Diak> diakok = new ArrayList<>();
    private ArrayList<Tanar> tanarok = new ArrayList<>();
    private ArrayList<Terem> termek = new ArrayList<>();
    private ArrayList<Oratipus> tantargyak = new ArrayList<>();
    private ArrayList<Ora> orarend = new ArrayList<>();

    public Iskola() {
        feltoltAdatokat();
    }

    private void feltoltAdatokat() {

        tanarok.add(new Tanar(1, "Tanar1", "Matek"));
        tanarok.add(new Tanar(2, "Tanar2", "Angol"));
        tanarok.add(new Tanar(3, "Tanar3", "Info"));
        tanarok.add(new Tanar(4, "Tanar4", "Fizika"));
        tanarok.add(new Tanar(5, "Tanar5", "Tori"));
        tanarok.add(new Tanar(6, "Tanar6", "Foldrajz"));
        tanarok.add(new Tanar(7, "Tanar7", "Kem"));
        tanarok.add(new Tanar(8, "Tanar8", "Bio"));
        tanarok.add(new Tanar(9, "Tanar9", "Matek"));
        tanarok.add(new Tanar(10, "Tanar10", "Angol"));

        termek.add(new Terem(1, "Terem1"));
        termek.add(new Terem(2, "Terem2"));
        termek.add(new Terem(3, "Terem3"));
        termek.add(new Terem(4, "Terem4"));
        termek.add(new Terem(5, "Terem5"));
        termek.add(new Terem(6, "Terem6"));
        termek.add(new Terem(7, "Terem7"));
        termek.add(new Terem(8, "Terem8"));
        termek.add(new Terem(9, "Terem9"));
        termek.add(new Terem(10, "Terem10"));

        tantargyak.add(new Oratipus("Matek"));
        tantargyak.add(new Oratipus("Fizika"));
        tantargyak.add(new Oratipus("Angol"));
        tantargyak.add(new Oratipus("Info"));
        tantargyak.add(new Oratipus("Tori"));
        tantargyak.add(new Oratipus("Foldrajz"));

        diakok.add(new Diak(1, "Diak1", "9A"));
        diakok.add(new Diak(2, "Diak2", "9A"));
        diakok.add(new Diak(3, "Diak3", "9A"));
        diakok.add(new Diak(4, "Diak4", "9A"));
        diakok.add(new Diak(5, "Diak5", "9A"));
        diakok.add(new Diak(6, "Diak6", "9B"));
        diakok.add(new Diak(7, "Diak7", "9B"));
        diakok.add(new Diak(8, "Diak8", "9B"));
        diakok.add(new Diak(9, "Diak9", "9B"));
        diakok.add(new Diak(10, "Diak10", "9B"));
        diakok.add(new Diak(11, "Diak11", "10A"));
        diakok.add(new Diak(12, "Diak12", "10A"));
        diakok.add(new Diak(13, "Diak13", "10A"));
        diakok.add(new Diak(14, "Diak14", "10A"));
        diakok.add(new Diak(15, "Diak15", "10A"));
        diakok.add(new Diak(16, "Diak16", "10B"));
        diakok.add(new Diak(17, "Diak17", "10B"));
        diakok.add(new Diak(18, "Diak18", "10B"));
        diakok.add(new Diak(19, "Diak19", "10B"));
        diakok.add(new Diak(20, "Diak20", "10B"));
        diakok.add(new Diak(21, "Diak21", "11A"));
        diakok.add(new Diak(22, "Diak22", "11A"));
        diakok.add(new Diak(23, "Diak23", "11A"));
        diakok.add(new Diak(24, "Diak24", "11A"));
        diakok.add(new Diak(25, "Diak25", "11A"));
        diakok.add(new Diak(26, "Diak26", "11B"));
        diakok.add(new Diak(27, "Diak27", "11B"));
        diakok.add(new Diak(28, "Diak28", "11B"));
        diakok.add(new Diak(29, "Diak29", "11B"));
        diakok.add(new Diak(30, "Diak30", "11B"));
        diakok.add(new Diak(31, "Diak31", "12A"));
        diakok.add(new Diak(32, "Diak32", "12A"));
        diakok.add(new Diak(33, "Diak33", "12A"));
        diakok.add(new Diak(34, "Diak34", "12A"));
        diakok.add(new Diak(35, "Diak35", "12A"));
        diakok.add(new Diak(36, "Diak36", "12B"));
        diakok.add(new Diak(37, "Diak37", "12B"));
        diakok.add(new Diak(38, "Diak38", "12B"));
        diakok.add(new Diak(39, "Diak39", "12B"));
        diakok.add(new Diak(40, "Diak40", "12B"));
        diakok.add(new Diak(41, "Diak41", "13A"));
        diakok.add(new Diak(42, "Diak42", "13A"));
        diakok.add(new Diak(43, "Diak43", "13A"));
        diakok.add(new Diak(44, "Diak44", "13A"));
        diakok.add(new Diak(45, "Diak45", "13A"));
        diakok.add(new Diak(46, "Diak46", "13B"));
        diakok.add(new Diak(47, "Diak47", "13B"));
        diakok.add(new Diak(48, "Diak48", "13B"));
        diakok.add(new Diak(49, "Diak49", "13B"));
        diakok.add(new Diak(50, "Diak50", "13B"));

        orarend.add(new Ora("9A", 1, 1, tantargyak.get(0), tanarok.get(0), termek.get(0)));
        orarend.add(new Ora("9A", 1, 2, tantargyak.get(1), tanarok.get(1), termek.get(1)));
        orarend.add(new Ora("9B", 1, 1, tantargyak.get(2), tanarok.get(2), termek.get(2)));
        orarend.add(new Ora("9B", 1, 2, tantargyak.get(3), tanarok.get(3), termek.get(3)));
        orarend.add(new Ora("10A", 1, 1, tantargyak.get(5), tanarok.get(5), termek.get(2)));
        orarend.add(new Ora("10A", 1, 2, tantargyak.get(0), tanarok.get(0), termek.get(3)));

    }

    public void csoportOrarend(String csoport) {
        System.out.println("\nOrarend: " + csoport);
        for (Ora o : orarend) {
            if (o.getCsoport().equalsIgnoreCase(csoport)) {
                o.kiirOra();
            }
        }
    }

    public void tanarHelye(String tanarNev, int nap, int ora) {
        boolean talalt = false;
        for (Ora o : orarend) {
            if (o.getTanar().getNev().equalsIgnoreCase(tanarNev)
                    && o.getNap() == nap && o.getOra() == ora) {
                System.out.println(tanarNev + " ekkor tanit: " + o.getCsoport() + " csoportnak.");
                talalt = true;
            }
        }
        if (!talalt) {
            System.out.println(tanarNev + " szabad ebben az idoben.");
        }
    }
}

public class Orarend {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Iskola iskola = new Iskola();

        System.out.println("Osszes terem: " + Terem.getOsszesTerem());

        while (true) {
            System.out.println("\n MENU ");
            System.out.println("1 - Csoport orarendje");
            System.out.println("2 - Tanar helye");
            System.out.println("3 - Kilepes");
            System.out.print("Valasz: ");
            String v = sc.nextLine();

            switch (v) {
                case "1":
                    System.out.print("Add meg a csoportot (pl. 10A): ");
                     String cs = sc.nextLine();
                    iskola.csoportOrarend(cs);
                    break;
                case "2":
                    System.out.print("Add meg a tanar nevet (pl. Tanar3): ");
                    String nev = sc.nextLine();
                    System.out.print("Nap (1-5): ");
                    int nap = Integer.parseInt(sc.nextLine());
                    System.out.print("Ora (1-6): ");
                    int ora = Integer.parseInt(sc.nextLine());
                    iskola.tanarHelye(nev, nap, ora);
                    break;
                case "3":
                    System.out.println("Kilepes...");
                    return;
                default:
                    System.out.println("Hibas valasz!");
            }
        }

    }
}
