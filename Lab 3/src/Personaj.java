public class Personaj {
    private String nume;
    private int viata;

    public Personaj(String nume, int viata) {
        this.nume = nume;
        this.viata = viata;
    }

    public void primesteRana(int dauna) {
        viata -= dauna;
        if (viata < 0) viata = 0;
        System.out.println(nume + " a primit " + dauna + " puncte dauna. Viata ramasa: " + viata);
    }

    public void afiseazaViata() {
        System.out.println(nume + " are " + viata + " puncte de viata.");
    }

    protected String getNume() { return nume; }
    protected int getViata() { return viata; }
    protected void setViata(int viata) { this.viata = viata; }
}
