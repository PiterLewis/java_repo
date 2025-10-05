package IG;
import javax.swing.*;
public class HelloSwing {
	public static void main(String[] args) {
		//TODO Primer mensaje
		JOptionPane.showMessageDialog(null, "Hello Swing!, I love Java");
		//TODO Mensaje interactivo
		String yourname = JOptionPane.showInputDialog("Your name?");
		System.out.println("Hello "+yourname);
		
		
		  JFrame frame = new JFrame("Hello Swing!!");
		  frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
		  frame.setSize(300,100); 
		  frame.setVisible(true); //sin esta instrucciÃ³n no se hace visible
		 	
		}
}