public class Archer extends Erou {
    protected int precizie;
    protected int agilitate;

    public Archer(String nume, int viata, int nivel, int precizie, int agilitate) {
        super(nume, viata, nivel);
        this.precizie = precizie;
        this.agilitate = agilitate;
    }

    public void trageSageata() {
        System.out.println(getNume() + " trage o săgeată cu precizie " + precizie + " și agilitate " + agilitate);
    }

    public void antrenament() {
        precizie += 4;
        agilitate += 2;
        System.out.println(getNume() + " s-a antrenat: Precizie " + precizie + ", Agilitate " + agilitate);
    }
}

