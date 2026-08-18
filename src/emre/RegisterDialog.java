package emre;


import javax.swing.*;
import java.awt.*;
//import java.awt.event.*;

public class RegisterDialog extends JDialog{

	public RegisterDialog(JFrame parent) {
        super(parent, "Register", true);

        JPanel panel = new JPanel(new GridLayout(4, 2));

        JTextField firstNameField = new JTextField();
        JTextField lastNameField = new JTextField();
        JPasswordField passwordField = new JPasswordField();

        panel.add(new JLabel("First Name:"));
        panel.add(firstNameField);

        panel.add(new JLabel("Last Name:"));
        panel.add(lastNameField);

        panel.add(new JLabel("Password:"));
        panel.add(passwordField);

        JButton registerButton = new JButton("Register");
        panel.add(new JLabel()); // boşluk
        panel.add(registerButton);

        add(panel);
        pack();
        setLocationRelativeTo(parent);

        registerButton.addActionListener(e -> {
            String fname = firstNameField.getText();
            String lname = lastNameField.getText();
            String pass = new String(passwordField.getPassword());

            if (fname.isEmpty() || lname.isEmpty() || pass.isEmpty()) {
                JOptionPane.showMessageDialog(this,"Please fill in all fields!");
                return;
            }

            User user = new User(fname, lname, pass);
            UserManager um = new UserManager();

            if (um.userExists(user.getFullName())) {
                JOptionPane.showMessageDialog(this, "This username is already taken.");
            } else {
                um.saveUser(user);
                JOptionPane.showMessageDialog(this, "Registration successful!");

            dispose();
            }
        });
    }
}
