/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package exercice1ajoptionpane;
import javax.swing.JOptionPane;
/**
 *
 * @author ralph
 */
public class Exercice1aJoptionpane {

    public static void main(String[] args) {
        String nom = JOptionPane.showInputDialog("Entrez votre nom :");
        JOptionPane.showMessageDialog(null, "Bonjour " + nom + " !");
    }
    
}
