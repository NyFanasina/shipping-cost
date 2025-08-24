package org.fango;

import java.util.Scanner;

public class App {
    static double LocalCost = 0.80;
    static double NationalCost = 2;
    static double InternationalCost = 8;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double weight = getWeight(scanner);
        int zone = getZone(scanner);

        // --- Colis et calcul ---
        Parcel parcel = new Parcel(weight, zone);
        double prix = ParcelService.calculateCost(parcel);

        System.out.println("\n✅ Le frais de livraison est : " + prix + " €");
        scanner.close();
    }

    public static double getWeight(Scanner scanner){
        double weight;
        while (true) {
            System.out.print("Entrez le poids du colis (en kg) : \n-> ");
            if (scanner.hasNextDouble()) {
                weight = scanner.nextDouble();
                if (weight > 0) {
                    break; // entrée valide
                } else {
                    System.out.println("❌ Entrée invalide ! Le poids doit être supérieur à 0.\n");
                }
            } else {
                System.out.println("❌ Entrée invalide ! Le poids doit être un nombre.\n");
                scanner.next(); // nettoyer l'entrée invalide
            }
        }
        return weight;
    }

    public static int getZone(Scanner scanner){
        int zone = 1000;
        while (true) {
            System.out.print("Entrez la zone de livraison (1 = Locale, 2 = Nationale, 3 = Internationale) : \n-> ");
            if (scanner.hasNextInt()) {
                zone = scanner.nextInt();
                if (zone >= 1 && zone <= 3) {
                    break; // entrée valide
                } else {
                    System.out.println("❌ Entrée invalide ! La zone doit être 1, 2 ou 3.\n");
                }
            } else {
                System.out.println("❌ Entrée invalide ! La zone doit être un entier (1, 2 ou 3).\n");
                scanner.next(); // nettoyer l'entrée invalide
            }
        }
        return zone;
    }
}