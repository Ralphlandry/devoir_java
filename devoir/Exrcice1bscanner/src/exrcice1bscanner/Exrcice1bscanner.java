/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package exrcice1bscanner;

import java.util.Scanner;

/**
 *
 * @author ralph
 */
public class Exrcice1bscanner {
 public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Entrer un premier nombre : ");
        int a = scanner.nextInt();
        System.out.print("Entrer un second nombre : ");
        int b = scanner.nextInt();
        int c;
        c = a + b;
        System.out.println("lA SOMME DE CES DEUX NOMBRES EST : " + c );
        
        if (a > b) {
            System.out.println(a + " est plus grand que " + b);
        } else if (a < b) {
            System.out.println(a + " est plus petit que " + b);
        } else {
            System.out.println("Les deux nombres sont égaux.");
        }
        
        int d;
        d = a * b;
        System.out.println("lE PRODUIT DE CES DEUX NOMBRES EST : " + d);
        
        if (b != 0){
            int quotient;
            quotient = a / b;
            System.out.println(" le quotient entre ces deux nombres es : " +quotient );
        }else {
            System.out.println("votre deuxieme nombre doit etre different de 0");
        }
        
    }
}
