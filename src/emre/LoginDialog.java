package emre;


import javax.swing.*;
import java.awt.*;


public class LoginDialog extends JDialog{
	
	private GameFrame gameFrame; 
	
	

	
	
	public LoginDialog(JFrame parent) {
        super(parent, "Login", true);
        this.gameFrame = (GameFrame) parent;
        

        JPanel panel = new JPanel(new GridLayout(3, 2));

        JTextField fullNameField = new JTextField();
        JPasswordField passwordField = new JPasswordField();

        panel.add(new JLabel("Full Name (Name Surname):"));
        panel.add(fullNameField);

        panel.add(new JLabel("Password:"));
        panel.add(passwordField);

        JButton loginButton = new JButton("Login");
        panel.add(new JLabel()); 
        panel.add(loginButton);

        add(panel);
        pack();
        setLocationRelativeTo(parent);
        
        
        

        loginButton.addActionListener(e -> {
            String fullName = fullNameField.getText().trim();
            String password = new String(passwordField.getPassword());

            if (fullName.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in all fields!");
                return;
            }

            UserManager um = new UserManager();
            if (um.login(fullName, password)) {
            	
            	gameFrame.setCurrentUserName(fullName);
                JOptionPane.showMessageDialog(this, "Login Successful!");
                BackgroundSelectionDialog bgDialog = new BackgroundSelectionDialog(gameFrame, selectedBackground -> {
                	DifficultySelectionDialog diffDialog = new DifficultySelectionDialog(gameFrame, selectedDifficulty -> {

                       
                        GamePanel gamePanel = new GamePanel(selectedDifficulty, selectedBackground);
                        gameFrame.getContentPane().removeAll();
                        gameFrame.add(gamePanel);
                        gameFrame.revalidate();
                        gameFrame.repaint();
                        gamePanel.requestFocusInWindow();
                    });
                	diffDialog.setVisible(true);
                	
                	
                });
                bgDialog.setVisible(true);
                dispose(); 
            } else {
                JOptionPane.showMessageDialog(this, "Incorrect username or password!");
            }
        });
    }
	
	
	
	
	
}





