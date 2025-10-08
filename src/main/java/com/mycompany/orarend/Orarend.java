package com.mycompany.orarend;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.util.*;

class Ember {
    protected int id;
    protected String nev;

    public Ember(int id, String nev) {
        this.id = id;
        this.nev = nev;
    }

    public String getNev() { return nev; }
    public int getId() { return id; }
    public String szerep() { return "Ember"; }
}

class Diak extends Ember {
    private String csoport;

    public Diak(int id, String nev, String csoport) {
        super(id, nev);
        this.csoport = csoport;
    }

    public String getCsoport() { return csoport; }

    @Override
    public String szerep() { return "Diak"; }
}

class Tanar extends Ember {
    private String szak;

    public Tanar(int id, String nev, String szak) {
        super(id, nev);
        this.szak = szak;
    }

    public String getSzak() { return szak; }

    @Override
    public String szerep() { return "Tanar"; }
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

    public String getNev() { return nev; }
    public static int getOsszesTerem() { return osszesTerem; }
}

class Oratipus {
    private String nev;
    public Oratipus(String nev) { this.nev = nev; }
    public String getNev() { return nev; }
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

    public String getCsoport() { return csoport; }
    public int getNap() { return nap; }
    public int getOra() { return ora; }
    public Tanar getTanar() { return tanar; }

    public void kiirOra() {
        System.out.println("Nap " + nap + ", ora " + ora + ": " +
                tantargy.getNev() + " - " + tanar.getNev() + " - " + terem.getNev());
    }
}

class Iskola {
    private ArrayList<Diak> diakok;
    private ArrayList<Tanar> tanarok;
    private ArrayList<Terem> termek;
    private ArrayList<Oratipus> tantargyak;
    private ArrayList<Ora> orarend;

    public Iskola() {
        betoltAdatokat();
    }

    private void betoltAdatokat() {
        Gson gson = new Gson();

        // Diákok
        Type diakType = new TypeToken<ArrayList<Diak>>(){}.getType();
        diakok = gson.fromJson(new InputStreamReader(getClass().getResourceAsStream("/diakok.json")), diakType);

        // Tanárok
        Type tanarType = new TypeToken<ArrayList<Tanar>>(){}.getType();
        tanarok = gson.fromJson(new InputStreamReader(getClass().getResourceAsStream("/tanarok.json")), tanarType);

        // Termek
        Type teremType = new TypeToken<ArrayList<Terem>>(){}.getType();
        termek = gson.fromJson(new InputStreamReader(getClass().getResourceAsStream("/termek.json")), teremType);

        // Tantargyak
        Type tantargyType = new TypeToken<ArrayList<Oratipus>>(){}.getType();
        tantargyak = gson.fromJson(new InputStreamReader(getClass().getResourceAsStream("/tantargyak.json")), tantargyType);

        // Orarend
        Type oraType = new TypeToken<ArrayList<Ora>>(){}.getType();
        orarend = gson.fromJson(new InputStreamReader(getClass().getResourceAsStream("/orarend.json")), oraType);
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
            System.out.println("\n--- MENU ---");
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
