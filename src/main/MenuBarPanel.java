package main;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

public class MenuBarPanel extends JMenuBar{
	public MenuBarPanel(MainFramePang parentFrame) {
		
		JMenu menu1 = new JMenu("Game");
		JMenu menu2 = new JMenu("Options");
		JMenu menu3 = new JMenu("Help");
		
		// GAME BAR
		
		JMenuItem item1_1 = new JMenuItem("Register");
		JMenuItem item1_2 = new JMenuItem("New");
		JMenuItem item1_3 = new JMenuItem("Quit");
		
		item1_1.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
					registerFrame registerScreen = null;
					// bazen 2 tıklama sayarda iki tane açmasın diye
					if (registerScreen == null || !registerScreen.isShowing()) {
						registerScreen = new registerFrame(parentFrame);
						registerScreen.setVisible(true);
	                }
			}
		});
		
		item1_2.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
					if(User.getInstance().isLoggedIn()) {
						parentFrame.startGame();
					}
					else {
						newFrame newScreen = null;
						// bazen 2 tıklama sayarda iki tane açmasın diye
						if (newScreen == null || !newScreen.isShowing()) {
							newScreen = new newFrame(parentFrame);
							newScreen.setVisible(true);
						}
					}
			}
		});
		
		item1_3.addActionListener(new ActionListener() {

			@Override
			public void actionPerformed(ActionEvent e) {
				parentFrame.quitGame();
			}
			
		});
		
		menu1.add(item1_1);
		menu1.add(item1_2);
		menu1.add(item1_3);
		this.add(menu1);
		
		// OPTIONS BAR
		
		JMenuItem item2_1 = new JMenuItem("History");
		JMenuItem item2_2 = new JMenuItem("High Score");
		JMenu subMenuDiff = new JMenu("Difficulty");
		
		
		item2_1.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				JOptionPane.showMessageDialog(null, User.getInstance().showInfo(), "User Scores", JOptionPane.INFORMATION_MESSAGE);
			}
		});
		
		item2_2.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
			        List<Score> top = getTop10ScoresFromFile();

			        if (top.isEmpty()) {
			            JOptionPane.showMessageDialog(null, "No scores found.");
			            return;
			        }

			        String text = "";
			        for (int i = 0; i < top.size(); i++)
			            text += top.get(i).getName() + ": " + top.get(i).toString() + "\n";

			        JOptionPane.showMessageDialog(null, text);

			    } catch (IOException ex) {
			        JOptionPane.showMessageDialog(null, "Error reading scores.");
			    }
		    
			}
		});
		
		JMenuItem itemDiff_1 = new JMenuItem("Novice");
		JMenuItem itemDiff_2 = new JMenuItem("Intermediate");
		JMenuItem itemDiff_3 = new JMenuItem("Advanced");
		JMenuItem itemDiff_4 = new JMenuItem("Extreme");
		itemDiff_1.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				User.getInstance().setDifficulty(Difficulty.Novice);
			}
		});
		itemDiff_2.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				User.getInstance().setDifficulty(Difficulty.Intermediate);
			}
		});
		itemDiff_3.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				User.getInstance().setDifficulty(Difficulty.Advanced);
			}
		});
		itemDiff_4.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				User.getInstance().setDifficulty(Difficulty.Extreme);
			}
		});
		subMenuDiff.add(itemDiff_1);
		subMenuDiff.add(itemDiff_2);
		subMenuDiff.add(itemDiff_3);
		subMenuDiff.add(itemDiff_4);
		
		menu2.add(item2_1);
		menu2.add(item2_2);
		menu2.add(subMenuDiff);
		
		this.add(menu2);
		
		// HELP BAR
		
		JMenuItem item3_1 = new JMenuItem("About");
		
		item3_1.addActionListener(new ActionListener() {
			
			@Override
			public void actionPerformed(ActionEvent e) {
				JOptionPane.showMessageDialog(parentFrame, "Developer: Arda Akar \nSchool number: 2023070218 \nSchool mail: arda.akar1@std.yeditepe.edu.tr ");
				
			}
		});
		
		menu3.add(item3_1);
		
		this.add(menu3);
	}
	public List<Score> getTop10ScoresFromFile() throws IOException {
	    List<Score> allScores = new ArrayList<>();

	    File usersDataFile = new File("usersData.csv");
	    if (!usersDataFile.exists()) return allScores;
	    BufferedReader breader = null;
	    try {
	    	breader = new BufferedReader(new FileReader(usersDataFile));
	        String line;

	        while ((line = breader.readLine()) != null) {
	            String[] row = line.split(",");
	            if (row.length >= 5) {
	                String date = row[2];
	                String time = row[3];
	                String scoreStr = row[4];
	                allScores.add(new Score(row[0],date, time, scoreStr));
	            }
	        }

	        Collections.sort(allScores); 

	        if (allScores.size() > 10) {
	            return allScores.subList(0, 10); // En iyi 10 skoru döndür
	        } else {
	            return allScores;
	        }

	    } catch (IOException e) {
	        e.printStackTrace();
	        return allScores;
	    }
	    finally {
	    	breader.close();
	    }
	    
	}
	
	
	
}
