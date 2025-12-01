/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package exercice2;

import javax.swing.JOptionPane;

/**
 *
 * @author ralph
 */
public class Exercice2 {

    public static void main(String[] args) {
            int a = Integer.parseInt(JOptionPane.showInputDialog("Entrez votre age :"));
            if (a<=26){
                JOptionPane.showMessageDialog(null,"Vous avez droit au tarif réduit.");
            }
    }
    
    
}
