package org.fango;

import java.util.Scanner;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Entrez le poids du colis (en kg) : ");
        double weight = scanner.nextDouble();

        System.out.println("Entrez la zone de livraison (1 = Locale, 2 = Nationale, 3 = Internationale) : ");
        int zone = scanner.nextInt();

        double price = 0;

        if (zone == 1) { // Locale
            if (weight <= 1) {
                price = 5;
            } else if (weight <= 5) {
                price = 10;
            } else {
                price = 20;
            }
        } else if (zone == 2) { // Nationale
            if (weight <= 1) {
                price = 10;
            } else if (weight <= 5) {
                price = 20;
            } else {
                price = 40;
            }
        } else if (zone == 3) { // Internationale
            if (weight <= 1) {
                price = 20;
            } else if (weight <= 5) {
                price = 40;
            } else {
                price = 80;
            }
        } else {
            System.out.println("Zone invalide !");
            return;
        }

        System.out.println("Le frais de livraison est : " + price + " €");
        scanner.close();
    }
}
