import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Zadatak: Napišite program koji učitava broj koji predstavlja iznos u eurima koji prodavačica treba uzvratiti klijentu.
        // Prodavačica uvijek uzvraća u najvećim novčanicama (kovanicama).
        // Program treba ispisati u koliko kojih novčanica (kovanica) treba uzvratiti.
        // Novčanice eura imaju vrijednost 500, 200, 100, 50, 20, 10 i 5 eura, a kovanice su od 2, 1, 0.50, 0.20, 0.10, 0.05, 0.02 i 0.01 eura.
        // Hint:
        // Kod klase Scanner koristiti
        // sc.nextDouble() ili
        // Double.parseDouble(sc.nextLine());
        //
        // Npr. ako je unesena vrijednost 1978, program treba ispisati:
        // Morate uzvratiti: 3*500, 2*200, 1*50, 1*20, 1*5, 1*2, 1*1

        Scanner sc = new Scanner(System.in);

        System.out.println("Unesite iznos za vratiti:");
        double iznos = Double.parseDouble(sc.nextLine());

        double[] vrijednosti = {
                500, 200, 100, 50, 20, 10, 5, 2, 1,
                0.5, 0.2, 0.1, 0.02, 0.01
        };

        final int pretvarac = 100;

        int[] vrijednostiCenti = new int[vrijednosti.length];

        // postavljanje iznosa u cente
        int iznosCenti = (int)(iznos * pretvarac);

        // pretvaranje vrijednosti u cente
        for (int i = 0; i < vrijednosti.length; i++) {
            double vrijednost = vrijednosti[i];
            vrijednostiCenti[i] = (int)(vrijednost * pretvarac);

//            System.out.println(vrijednostiCenti[i]);
        }

        for (int i = 0; i < vrijednostiCenti.length; i++) {
            // uzimanje cijele kolicine od vrijednosti
            int kolicina = iznosCenti / vrijednostiCenti[i];

            if (kolicina > 0) {
                System.out.println("Morate uzvratiti: " + kolicina + " x " + vrijednosti[i]);
            }

            // uzimanje ostatka
            iznosCenti = iznosCenti % vrijednostiCenti[i];
        }

    }
}