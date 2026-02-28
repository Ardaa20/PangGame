package main;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class registerFrame extends JDialog{

	private JTextField nameField;
    private JPasswordField passwordField1;
    private JPasswordField passwordField2;
    private JButton registerButton;
	
	
	public registerFrame(JFrame parent) {
		super(parent,"Register",true);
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

        passwordField1 = new JPasswordField(15);
        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        panel.add(passwordField1, gbc);
        
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.anchor = GridBagConstraints.EAST;
        panel.add(new JLabel("Password again:"), gbc);

        passwordField2 = new JPasswordField(15);
        gbc.gridx = 1;
        gbc.anchor = GridBagConstraints.WEST;
        panel.add(passwordField2, gbc);

        registerButton = new JButton("Register");
        
        registerButton.addActionListener(e -> {
            

            try {
				this.registerHandler();
			} catch (registerLoginException e1) {
				JOptionPane.showMessageDialog(null, "ERROR: " + e1.getMessage(), "ERROR", JOptionPane.ERROR_MESSAGE);
			} catch (IOException e1) {
				e1.printStackTrace();
			}
            
        });
        
        
        
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        panel.add(registerButton, gbc);
		
        
		this.setContentPane(panel);
		
		setLocationRelativeTo(parent); 
		
		
	}
	
	private void registerHandler() throws registerLoginException, IOException{
			
		String name = nameField.getText();
        String password1 = new String(passwordField1.getPassword());
        String password2 = new String(passwordField2.getPassword());
        
        if (name.isEmpty() || password1.isEmpty() || password2.isEmpty()) throw new registerLoginException("Fields cannot be empty");
        
		if(!password1.equals(password2)) throw new registerLoginException("Password does not match");
		
		name = name.stripTrailing(); // Sondaki bosluklari siler
		password1 = password1.stripTrailing(); // Sondaki bosluklari siler
		password2 = password2.stripTrailing(); // Sondaki bosluklari siler
		
		if (name.contains(",")) throw new registerLoginException("There can not be comma ',' at name");
		if (password1.contains(",")) throw new registerLoginException("There can not be comma ',' at password");
		if (password2.contains(",")) throw new registerLoginException("There can not be comma ',' at password again");
		
		if (name.contains(" ")) throw new registerLoginException("There can not be empty space at name");
		if (password1.contains(" ")) throw new registerLoginException("There can not be empty space at password");
		if (password2.contains(" ")) throw new registerLoginException("There can not be empty space at password again");
		
		File usersDataFile = new File("usersData.csv");
		if(!usersDataFile.exists()) usersDataFile.createNewFile(); // yok ise olusturur
		String line;
		BufferedReader breader = new BufferedReader(new FileReader(usersDataFile));
		BufferedWriter bwriter = new BufferedWriter(new FileWriter(usersDataFile,true)); // burdaki true onceki datalarin silinmeyip ustune eklenmesini saglar dosya var ise.
		
		
		
		boolean nameFound = false;
		
		while( (line = breader.readLine()) != null) {
			String[] row = line.split(",");
			if(row[0].equals(name)) {
				nameFound = true;
				break;
			}
		}
		
		breader.close();
		if(nameFound) throw new registerLoginException("Name is already used");
		
		String addLine = name + "," + password1 + ",,,";
		bwriter.write(addLine);
		bwriter.newLine();
		
		bwriter.close();
		
		
	}
}
