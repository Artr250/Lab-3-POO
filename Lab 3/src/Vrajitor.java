public class Vrajitor extends Archer {
    private int mana;
    private int magie;

    public Vrajitor(String nume, int viata, int nivel, int precizie, int agilitate, int mana) {
        super(nume, viata, nivel, precizie, agilitate);
        this.mana = mana;
        this.magie = 50; // puncte inițiale de magie
    }

    public void aruncaVrajba(String vraja) {
        if (mana >= 10) {
            mana -= 10;
            System.out.println(getNume() + " aruncă vraja '" + vraja + "'. Mana ramasa: " + mana);
        } else {
            System.out.println(getNume() + " nu are destula mana!");
        }
    }

    public void regenereazaMana(int val) {
        mana += val;
        System.out.println(getNume() + " si-a regenerat mana cu " + val + ". Mana curenta: " + mana);
    }

    public void statusComplet() {
        System.out.println("Vrajitor: " + getNume() +
                " | Viata: " + getViata() +
                " | Nivel: " + nivel +
                " | Precizie: " + precizie +
                " | Agilitate: " + agilitate +
                " | Mana: " + mana +
                " | Magie: " + magie);
    }
}
