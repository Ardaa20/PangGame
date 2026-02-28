package main;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.JPanel;

import entity.ImageChanger;
import items.ItemType;

public class InfoPanel extends JPanel{
	
	private GamePanel gp;
    private Font arcadeFont;
    private BufferedImage itemSheet;
    private BufferedImage[] icons;
    private String[] levelNames;
    public int level = 1;
    public ItemType currentItem = ItemType.NONE;
    public BufferedImage itemImage;
    private int points;
	public InfoPanel(GamePanel gp) {
		this.setPreferredSize(new Dimension(768,80));
		this.setBackground(Color.BLACK);
		this.gp = gp;
		icons = new BufferedImage[5];
		levelNames = new String[3];
		try {
			arcadeFont = Font.createFont(Font.TRUETYPE_FONT, new File("arcade_game.ttf")).deriveFont(16f);
			itemSheet = ImageIO.read(getClass().getResourceAsStream("/Items_Weapons.png"));
			itemSheet = ImageChanger.makeTransparent(itemSheet, 0xFF679656);
		} catch (FontFormatException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		loadIconsAndNames();
		
	}
	
	private void loadIconsAndNames() {
		icons[0] = itemSheet.getSubimage(8, 198, 16, 16);
		
		levelNames[0] = "ATHENS";
		levelNames[1] = "MT-KETRIN";
		levelNames[2] = "LENINGRAD";
	}
	public void update() {
		this.points = gp.totalPoint;
		
	}
	public void nextLevel() {
		level = gp.levelM.level;
		currentItem = ItemType.NONE;
	}
	
	
	@Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;

        if(gp.inTransition) {
        	g2.setColor(Color.BLACK);
        	return;
        }
        g2.setColor(Color.WHITE);

        // Fontu ayarla
        g2.setFont(arcadeFont);

        // Örnek yazılar
        g2.drawString("PLAYER-1:", 20, 16);
        g2.drawString("" + points, 140, 36);
        for(int i = 0; i < gp.player.life; i++) {        	
        	g2.drawImage(icons[0], 20+(i*36), 40, 36, 36, this);
        }
        
        if(currentItem != ItemType.NONE) {
        	g2.drawImage(itemImage, 190, 40, 36, 36, this);
        }
        
        g2.drawString("" + levelNames[level-1], 324, 16);
        g2.drawString("1-"+level+" STAGE" , 324, 48);
        
        
    }
}
