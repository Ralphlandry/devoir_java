/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package exercice6b;
import java.util.Scanner;
/**
 *
 * @author ralph
 */
public class Exercice6b {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Jusqu’à quel chiffre voulez-vous compter ? ");
        int max = scanner.nextInt();

        for (int i = 1; i <= max; i++) {
            System.out.println(i);
        }
    }
}

    

