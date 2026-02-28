package main;
import java.awt.*;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.*;

public class IntroPanel extends JPanel {
    private Image introImage;

    public IntroPanel() {
        // Intro.png'yi yükle
    	try {
			introImage = ImageIO.read(getClass().getResourceAsStream("/Intro.png"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        setPreferredSize(new Dimension(768, 416)); // 416+160
        
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(introImage, 0, 0, getWidth(), getHeight(), this);
    }
}

