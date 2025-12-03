package Hotel;
import java.util.Scanner;

public class ZeniaEDhomave {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int totalDhomat = 0;
        int totaliDhomaveTezena = 0;

            int numKateve;
            do {
                System.out.print("Shkruani numrin e kateve në hotel (te pakten 1): ");
                numKateve = scanner.nextInt();
                if (numKateve < 1) {
                    System.out.println("Ju lutemi shkruani te pakten 1 kat:");
                }
            } while (numKateve < 1);

            for (int kati = 1; kati <= numKateve; kati++) {
                int dhomaNeKat;
                do {
                    System.out.print("Vendos numrin e dhomave per kat: " + kati + " (maximum 10): ");
                    dhomaNeKat = scanner.nextInt();
                    if (dhomaNeKat < 1 || dhomaNeKat > 10) {
                        System.out.println("Ju lutemi vendosni nje numer midis 1 dhe 10.");
                    }
                } while (dhomaNeKat < 1 || dhomaNeKat > 10);

                int DhomatEZena;
                do {
                    System.out.print("Shkruani numrin e dhomave te zena ne kat " + kati + ": ");
                    DhomatEZena = scanner.nextInt();
                    if (DhomatEZena < 0 || DhomatEZena > dhomaNeKat) {
                        System.out.println("Ju lutemi vendosni nje numer midis 0 dhe " + dhomaNeKat );
                    }
                } while (DhomatEZena < 0 || DhomatEZena > dhomaNeKat);

                totalDhomat += dhomaNeKat;
                totaliDhomaveTezena += DhomatEZena;
            }

            int DhomaTeDisponueshme = totalDhomat - totaliDhomaveTezena;
            double ShkallaEZenies = (totalDhomat > 0) ? ((double) totaliDhomaveTezena / totalDhomat) * 100 : 0;

            System.out.println("\n--- Raporti i hotelit ---");
            System.out.println("Totali i dhomave: " + totalDhomat);
            System.out.println("Dhomat e zena: " + totaliDhomaveTezena);
            System.out.println("Dhomat e disponueshme: " + DhomaTeDisponueshme);
            System.out.printf("Hoteli eshte i zene: %.2f%%\n", ShkallaEZenies);

        }
    }
