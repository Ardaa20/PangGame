package main;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.HeadlessException;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import javax.swing.JFrame;
import javax.swing.JPanel;

public class MainFramePang extends JFrame{
	
	private GamePanel gamePanel;
	private IntroPanel introPanel;
	private MenuBarPanel menuBar;
	
	
	public MainFramePang() {
		super("Pang");
		menuBar = new MenuBarPanel(this);
		this.setJMenuBar(menuBar);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new BorderLayout());
		
		
		
		showIntro();
		
	}
	
	public void showIntro() {
		this.getContentPane().removeAll();
		this.setJMenuBar(menuBar);
		introPanel = new IntroPanel();
        add(introPanel, BorderLayout.CENTER);
        pack();       
        revalidate();
        repaint();
	}

    public void startGame() {
    	this.getContentPane().removeAll();
    	this.setJMenuBar(menuBar);
    	if (gamePanel != null) {
            remove(gamePanel);
            gamePanel = null;
        }
    	gamePanel = new GamePanel();
    	
        add(gamePanel, BorderLayout.CENTER);
        add(gamePanel.infoPanel, BorderLayout.SOUTH);
        pack();  
        revalidate(); //layout güncellensin, yeni panel düzgün yerleşsin.
        repaint(); //panel çizilsin, ekranda görünmeye başlasın.
        gamePanel.startGameThread();
        gamePanel.requestFocusInWindow();
    }
    public void quitGame() {
    	gamePanel.sound.stop();
        if (gamePanel != null) {
        	gamePanel.stopGameThread();
            remove(gamePanel);
            gamePanel = null;
            revalidate(); 
            repaint(); 
            //User.getInstance().logout(); // istersen logout istersen log in kalsin
            showIntro();
        }
    }
    public void endGame(int points) {
    	File usersDataFile = new File("usersData.csv");
		LocalDate currentDate = LocalDate.now();
        LocalTime currentTime = LocalTime.now();

        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");

        String formattedDate = currentDate.format(dateFormatter);
        String formattedTime = currentTime.format(timeFormatter);
        
		String addLine = User.getInstance().getName() + ",," + formattedDate + "," +formattedTime + "," +points;
		try {
			BufferedWriter bwriter = new BufferedWriter(new FileWriter(usersDataFile,true)); // burdaki true onceki datalarin silinmeyip ustune eklenmesini saglar dosya var ise.
			bwriter.write(addLine);
			bwriter.newLine();
			User.getInstance().addScore(new Score(User.getInstance().getName(),formattedDate,formattedTime,String.valueOf(points)));
			bwriter.close();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	this.getContentPane().removeAll();
        this.setJMenuBar(menuBar);
        
        ResultPanel resultPanel = new ResultPanel(points);

        add(resultPanel, BorderLayout.CENTER);
        pack();
        revalidate();
        repaint();
    }
	
}
