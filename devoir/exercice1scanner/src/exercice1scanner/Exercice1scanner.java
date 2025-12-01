/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package exercice1scanner;
import java.util.Scanner;
/**
 *
 * @author ralph
 */
public class Exercice1scanner {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Entrer votre nom : ");
        String nom = scanner.nextLine();
        System.out.print("Bonjour "+ nom + " !");
    }
    
    
}
