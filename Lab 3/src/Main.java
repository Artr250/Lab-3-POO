import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Creează personajul tău ===");
        System.out.println("1. Archer");
        System.out.println("2. Vrajitor");
        System.out.print("Alege tipul personajului: ");
        int tip = sc.nextInt();
        sc.nextLine(); // consum newline

        System.out.print("Nume: ");
        String nume = sc.nextLine();
        System.out.print("Viata: ");
        int viata = sc.nextInt();
        System.out.print("Nivel: ");
        int nivel = sc.nextInt();
        System.out.print("Precizie: ");
        int precizie = sc.nextInt();
        System.out.print("Agilitate: ");
        int agilitate = sc.nextInt();

        if (tip == 1) {
            // Creare Archer
            Archer archer = new Archer(nume, viata, nivel, precizie, agilitate);
            int optiune;
            do {
                System.out.println("\n=== MENIU (Archer) ===");
                System.out.println("1. Trage săgeată");
                System.out.println("2. Primeste rana");
                System.out.println("3. Antrenament");
                System.out.println("4. Creste nivel");
                System.out.println("5. Afiseaza status");
                System.out.println("0. Iesire");
                System.out.print("Alege: ");
                optiune = sc.nextInt();

                switch (optiune) {
                    case 1 -> archer.trageSageata();
                    case 2 -> {
                        System.out.print("Introdu dauna: ");
                        int dmg = sc.nextInt();
                        archer.primesteRana(dmg);
                    }
                    case 3 -> archer.antrenament();
                    case 4 -> archer.cresteNivel();
                    case 5 -> System.out.println("Archer: " + archer.getNume() + " | Viata: " + archer.getViata() +
                            " | Nivel: " + archer.nivel + " | Precizie: " + archer.precizie + " | Agilitate: " + archer.agilitate);
                    case 0 -> System.out.println("Iesire din joc...");
                    default -> System.out.println("Optiune invalida!");
                }
            } while (optiune != 0);

        } else if (tip == 2) {
            // Creare Vrajitor
            System.out.print("Mana: ");
            int mana = sc.nextInt();
            Vrajitor vrajitor = new Vrajitor(nume, viata, nivel, precizie, agilitate, mana);
            int optiune;
            do {
                System.out.println("\n=== MENIU (Vrajitor) ===");
                System.out.println("1. Trage săgeată");
                System.out.println("2. Primeste rana");
                System.out.println("3. Arunca vrajba");
                System.out.println("4. Creste nivel");
                System.out.println("5. Antrenament");
                System.out.println("6. Afiseaza status");
                System.out.println("0. Iesire");
                System.out.print("Alege: ");
                optiune = sc.nextInt();
                sc.nextLine(); // consum newline

                switch (optiune) {
                    case 1 -> vrajitor.trageSageata();
                    case 2 -> {
                        System.out.print("Introdu dauna: ");
                        int dmg = sc.nextInt();
                        vrajitor.primesteRana(dmg);
                    }
                    case 3 -> {
                        sc.nextLine();
                        System.out.print("Introdu numele vrajii: ");
                        String vraja = sc.nextLine();
                        vrajitor.aruncaVrajba(vraja);
                    }
                    case 4 -> vrajitor.cresteNivel();
                    case 5 -> vrajitor.antrenament();
                    case 6 -> vrajitor.statusComplet();
                    case 0 -> System.out.println("Iesire din joc...");
                    default -> System.out.println("Optiune invalida!");
                }
            } while (optiune != 0);

        } else {
            System.out.println("Tip personaj invalid!");
        }

        sc.close();
    }
}

