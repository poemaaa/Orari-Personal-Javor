import java.util.Scanner;

public class OrariJavor {
   
    private String[] ditet = {
        "E Hënë", "E Martë", "E Mërkurë", "E Enjte", 
        "E Premte", "E Shtunë", "E Diel"
    };
    private String[] aktivitetet = new String[7];

 
    public OrariJavor() {
        aktivitetet[0] = "Mësimi (09:00 - 13:00), Pushimi (14:00 - 16:00), Argëtimi (19:00 - 21:00)";
        aktivitetet[1] = "Mësimi (10:00 - 14:00), Aktivitet fizik (17:00 - 18:00), Pushimi";
        aktivitetet[2] = "Mësimi (09:00 - 12:00), Lexim / Kurs (15:00 - 17:00), Argëtimi";
        aktivitetet[3] = "Mësimi (10:00 - 14:00), Pushimi (15:00 - 18:00), Argëtimi";
        aktivitetet[4] = "Mësimi (09:00 - 12:00), Përsëritje (14:00 - 16:00), Argëtimi";
        aktivitetet[5] = "Pushimi, Argëtimi, Kohë e lirë";
        aktivitetet[6] = "Pushimi, Përgatitje për javën e re";
    }

    public void vendosAktivitetin(int indeksiDites, String aktivitetiRi) {
        if (indeksiDites >= 0 && indeksiDites < 7) {
            aktivitetet[indeksiDites] = aktivitetiRi;
        }
    }


    public void shfaqOrarin() {
        System.out.println("=== ORARI PERSONAL JAVOR ===");
        for (int i = 0; i < ditet.length; i++) {
            System.out.println(ditet[i] + ": " + aktivitetet[i]);
        }
        System.out.println("============================");
    }

    public static void main(String[] args) {
        OrariJavor orari = new OrariJavor();
        
 
        orari.shfaqOrarin();

        Scanner scanner = new Scanner(System.in);
        System.out.print("\nDëshironi të ndryshoni ndonjë ditë? (po/jo): ");
        String pergjigjja = scanner.nextLine();

        if (pergjigjja.equalsIgnoreCase("po")) {
            System.out.print("Zgjidhni ditën (1 = E Hënë ... 7 = E Diel): ");
            int dita = scanner.nextInt();
            scanner.nextLine(); 

            if (dita >= 1 && dita <= 7) {
                System.out.print("Shkruani aktivitetet (p.sh. Mësimi, Pushimi, Argëtimi): ");
                String aktivitetiRi = scanner.nextLine();
                orari.vendosAktivitetin(dita - 1, aktivitetiRi);
                System.out.println("\nOrari i përditësuar:");
                orari.shfaqOrarin();
            } else {
                System.out.println("Ditë e pavlefshme.");
            }
        }
        scanner.close();
    }
}
