/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package exercice3b;

import java.util.Scanner;

/**
 *
 * @author ralph
 */
public class Exercice3b {

    public static void main(String[] args) {
     Scanner scanner = new Scanner(System.in);
        int dep;

        do {
            System.out.print("Entrez votre numéro de département (entre 1 et 99) : ");
            dep = scanner.nextInt();

            if (dep < 1 || dep > 99) {
                System.out.println("Nombre invalide. Veuillez recommencer.");
            }

        } while (dep < 1 || dep > 99);

        
        if (dep == 75 || dep == 77 || dep == 78 || dep == 91 || dep == 92 || dep == 93 || dep == 94 || dep == 95) {
            System.out.println("Vous habitez en Île-de-France.");
        } else {
            System.out.println("Vous n'habitez pas en Île-de-France.");
        }

    }
    
}
