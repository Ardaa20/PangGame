package main;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.GraphicsEnvironment;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

import entity.ImageChanger;

public class ResultPanel extends JPanel{
	public ResultPanel(int points) {
        setLayout(new BorderLayout());
        setBackground(Color.BLACK);
        setPreferredSize(new Dimension(768, 416)); // 416
        
        Font arcadeFont = null;
        try {
			arcadeFont = Font.createFont(Font.TRUETYPE_FONT, new File("arcade_game.ttf")).deriveFont(32f);
		} catch (FontFormatException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
        JLabel label = new JLabel("Your Score: " + points, SwingConstants.CENTER);
        label.setFont(arcadeFont);
        label.setForeground(Color.WHITE);

        add(label, BorderLayout.CENTER);
    }
}
