public class Erou extends Personaj {
    protected int nivel;

    public Erou(String nume, int viata, int nivel) {
        super(nume, viata);
        this.nivel = nivel;
    }

    public void cresteNivel() {
        nivel++;
        System.out.println(getNume() + " a atins nivelul " + nivel);
    }

    public void infoErou() {
        System.out.println("Erou: " + getNume() + " | Nivel: " + nivel);
    }
}
