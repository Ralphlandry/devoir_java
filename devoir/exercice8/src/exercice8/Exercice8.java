/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package exercice8;
import java.util.Scanner;
/**
 *
 * @author ralph
 */
public class Exercice8 {

   public static void main(String[] args) {
        for (int i = 1; i <= 50; i++) {
            if (i % 5 == 0) {
                System.out.println(i + " est un multiple de 5");
            }
        }
        
        
        //programme ameliorer
        Scanner scanner = new Scanner(System.in);
        System.out.print("Entrez un nombre pour afficher ses multiples jusqu’à 50 : ");
        int n = scanner.nextInt();

        for (int i = 1; i <= 50; i++) {
            if (i % n == 0) {
                System.out.println(i + " est un multiple de " + n);
            } else {
                System.out.println(i + " n’est pas un multiple de " + n);
            }
        }
        
    }
}
