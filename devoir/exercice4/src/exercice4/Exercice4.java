/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package exercice4;
import java.util.Scanner;
/**
 *
 * @author ralph
 */
public class Exercice4 {

   public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Entrez le premier nombre : ");
        int a = scanner.nextInt();
        System.out.print("Entrez le deuxième nombre : ");
        int b = scanner.nextInt();

        int produit = a * b;

        if (produit > 0) {
            System.out.println("Le produit est positif.");
        } else if (produit < 0) {
            System.out.println("Le produit est négatif.");
        } else {
            System.out.println("Le produit est nul.");
        }
    }
}
