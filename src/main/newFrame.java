package main;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class newFrame extends JDialog{
	private JTextField nameField;
    private JPasswordField passwordField;
    private JButton loginButton;
	
    private MainFramePang mainFrame;
	
	public newFrame(MainFramePang parent) {
		super(parent,"Login",true);
		this.mainFrame = parent;
		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		setSize(400,300);

		JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5); // Itemler arasındaki padding

        
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.EAST;
        panel.add(new JLabel("Name:"), gbc);

        nameField = new JTextField(15);
        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        panel.add(nameField, gbc);

        
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.EAST;
        panel.add(new JLabel("Password:"), gbc);

        passwordField = new JPasswordField(15);
        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        panel.add(passwordField, gbc);
        
        

        loginButton = new JButton("Login");
        
        loginButton.addActionListener(e -> {
            

            try {
				this.loginHandler();
			} catch (registerLoginException e1) {
				JOptionPane.showMessageDialog(null, "ERROR: " + e1.getMessage(), "ERROR", JOptionPane.ERROR_MESSAGE);
			} catch (IOException e1) {
				e1.printStackTrace();
			}
            
        });
        
        
        
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(loginButton, gbc);
		
        
		this.setContentPane(panel);
		
		setLocationRelativeTo(parent); 
		
		
	}
	
	private void loginHandler() throws registerLoginException, IOException{
		
		
		String name = nameField.getText();
        String password = new String(passwordField.getPassword());
        
        name = name.stripTrailing(); // Sondaki bosluklari siler
        password = password.stripTrailing(); // Sondaki bosluklari siler
        
        if (name.isEmpty() || password.isEmpty()) throw new registerLoginException("Fields cannot be empty");
       		
		
		if (name.contains(",")) throw new registerLoginException("There can not be comma ',' at name");
		if (password.contains(",")) throw new registerLoginException("There can not be comma ',' at password");
		
		if (name.contains(" ")) throw new registerLoginException("There can not be empty space at name");
		if (password.contains(" ")) throw new registerLoginException("There can not be empty space at password");
		
		File usersDataFile = new File("usersData.csv");
		if(!usersDataFile.exists()) usersDataFile.createNewFile(); // yok ise olusturur
		String line;
		BufferedReader breader = new BufferedReader(new FileReader(usersDataFile));
		
		boolean nameFound = false;
		boolean isPasswordTrue = false;
		
		while( (line = breader.readLine()) != null) {
			String[] row = line.split(",");
			if(row[0].equals(name)) {
				nameFound = true;
					if(row[1].equals(password)) { 
						isPasswordTrue = true;
					}
					if(row.length >= 5) User.getInstance().addScore(new Score(row[0],row[2],row[3],row[4]));
			}
		}
		
		breader.close();
		if(!nameFound) throw new registerLoginException("There is no user with that name");
		else if(!isPasswordTrue) throw new registerLoginException("Password is wrong");
		
		
		
		User.getInstance().login(name); // Starts the game here it starts at main with logged true
		mainFrame.startGame();
		dispose();
		
		
	}
}
