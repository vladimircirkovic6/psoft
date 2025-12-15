/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import forms.FormaLogin;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JPanel;

/**
 *
 * @author Vladimir
 */
public class Main {
    
    public static void main(String[] args) {
        
        JDialog glavniProzor = new JDialog((JFrame)null, "APP", true);
        JPanel panel = new FormaLogin();
        glavniProzor.add(panel);
        glavniProzor.pack();
        glavniProzor.setVisible(true);
        
    }
    
}
