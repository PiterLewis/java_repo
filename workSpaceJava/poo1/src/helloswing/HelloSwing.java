package helloswing;

import javax.swing.*;

public class HelloSwing {
    public static void main(String[] args) {
        // TODO Primer mensaje
        JOptionPane.showMessageDialog(null, "Hello Swing!, I love Java");
        // TODO Mensaje interactivo
        String yourname = JOptionPane.showInputDialog("Your name?");
        System.out.println("Hello " + yourname);
    }
}