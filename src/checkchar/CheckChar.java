/*Contributor 
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package checkchar;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class CheckChar {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String sent = JOptionPane.showInputDialog ("Enter a sentence");
         sent = sent + " ";
	 int pos = sent.indexOf ('-');
         if (pos >= 0 )
	    System.out.println ("The hypthen was found at position " + (pos+1));//we can add 1 to pos as humans count from 1
         else
            System.out.println ("The hypthen was not found");
    }
    
}
