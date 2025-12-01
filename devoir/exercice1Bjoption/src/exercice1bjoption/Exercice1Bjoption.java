/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package exercice1bjoption;
import javax.swing.JOptionPane;

/**
 *
 * @author ralph
 */
public class Exercice1Bjoption {

       public static void main(String[] args) {
        int a = Integer.parseInt(JOptionPane.showInputDialog("Entrez le premier entier :"));
        int b = Integer.parseInt(JOptionPane.showInputDialog("Entrez le deuxième entier :"));
    
        int c;
        c = a + b;
        JOptionPane.showMessageDialog(null,"lA SOMME DE CES DEUX NOMBRES EST : " + c );
        
        String message;
        if (a > b) {
            message = a + " est plus grand que " + b;
        } else if (a < b) {
            message = a + " est plus petit que " + b;
        } else {
            message = "Les deux nombres sont égaux.";
        }

        JOptionPane.showMessageDialog(null, message);

        int d;
        d = a * b;
        JOptionPane.showMessageDialog(null,"lE PRODUIT DE CES DEUX NOMBRES EST : " + d);
        
        if (b != 0){
            int quotient;
            quotient = a / b;
            JOptionPane.showMessageDialog(null," le quotient entre ces deux nombres es : " +quotient );
        }else {
            JOptionPane.showMessageDialog(null,"votre deuxieme nombre doit etre different de 0");
        }

    
}
}

