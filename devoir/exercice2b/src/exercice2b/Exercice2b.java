/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package exercice2b;
import java.util.Scanner;
/**
 *
 * @author ralph
 */
public class Exercice2b {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Entrez votre âge : ");
        int age = scanner.nextInt();

        if (age < 26 || age > 65) {
            System.out.println("Vous avez droit au tarif réduit.");
        } else {
            System.out.println("Vous n'avez pas droit au tarif réduit.");
        }
    
    }
    
}
