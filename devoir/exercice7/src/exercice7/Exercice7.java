/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package exercice7;
import java.util.Scanner;
/**
 *
 * @author ralph
 */
public class Exercice7 {

 public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Entrez un chiffre : ");
        int n = scanner.nextInt();

        // Pair ou impair
        if (n % 2 == 0) {
            System.out.println(n + " est pair.");
        } else {
            System.out.println(n + " est impair.");
        }

        // Vérification des intervalles
        if ((n > 10 && n < 15) || (n > 16 && n < 28)) {
            System.out.println(n + " est compris dans l’intervalle demandé.");
        } else {
            System.out.println(n + " n’est pas dans l’intervalle.");
        }
    }
}
