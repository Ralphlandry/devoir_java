/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package exercice9;
import java.util.Scanner;
/**
 *
 * @author ralph
 */
public class Exercice9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int nbAleatoire = (int)(Math.random() * 10 + 1);
        int essai;
        int compteur = 0;

        do {
            System.out.print("Devinez le nombre (entre 1 et 10) : ");
            essai = scanner.nextInt();
            compteur++;

            if (essai < nbAleatoire) {
                System.out.println("Trop petit !");
            } else if (essai > nbAleatoire) {
                System.out.println("Trop grand !");
            }

        } while (essai != nbAleatoire);

        System.out.println("Bravo ! Vous avez trouvé en " + compteur + " essai(s).");
    
    
}
