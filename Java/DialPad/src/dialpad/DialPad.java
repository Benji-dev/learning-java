/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package dialpad;

/**
 *
 * @author Naomi Nganga
 */

import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class DialPad {

    public static void main(String[] args) {
        // Create the main frame for the dialer
        JFrame frame = new JFrame("My Dialer");
        frame.setSize(300, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Top panel for input fields (contact name and contact number)
        JPanel topPanel = new JPanel(new GridLayout(2, 2));
        topPanel.add(new JLabel("Contact Name:"));
        JTextField contactNameField = new JTextField();
        topPanel.add(contactNameField);
        topPanel.add(new JLabel("Contact No:"));
        JTextField contactNOField = new JTextField();
        topPanel.add(contactNOField);
        frame.add(topPanel, BorderLayout.NORTH);

        // Dial pad with buttons 1-9, 0, *, #
        JPanel dialPad = new JPanel(new GridLayout(4, 3));
        String[] buttons = {"1", "2", "3", "4", "5", "6", "7", "8", "9", "*", "0", "#"};
        JTextField display = new JTextField();
        frame.add(display, BorderLayout.CENTER); // Add the display in the center

        // Add buttons to the dial pad
        for (String text : buttons) {
            JButton button = new JButton(text);
            button.addActionListener(e -> display.setText(display.getText() + text)); // Add the digit to the display
            dialPad.add(button);
        }

        frame.add(dialPad, BorderLayout.CENTER); // Add the dial pad to the center

        // Dial button to initiate the dialing action
        JButton dialButton = new JButton("Dial");
        dialButton.addActionListener(e -> JOptionPane.showMessageDialog(frame, "Dialing " + contactNOField.getText()));
        frame.add(dialButton, BorderLayout.SOUTH); // Add the dial button at the bottom

        // Set frame visibility
        frame.setVisible(true);
    }
}