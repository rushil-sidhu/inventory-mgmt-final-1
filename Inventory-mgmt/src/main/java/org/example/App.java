package org.example;

import org.example.form.Loginpage;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            new Loginpage().setVisible(true);
        });
    }
}
