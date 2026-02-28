package tiles;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.Graphics2D;
import java.awt.Shape;
import java.awt.font.FontRenderContext;
import java.awt.font.GlyphVector;
import java.io.File;
import java.io.IOException;

public class TimerA {

    public int time;
    private long lastUpdate;
    private Font arcadeFont;
    public TimerA(int t) {
    	
    	this.time = t;
        this.lastUpdate = System.currentTimeMillis();
        try {
			arcadeFont = Font.createFont(Font.TRUETYPE_FONT, new File("arcade_game.ttf")).deriveFont(32f);
		} catch (FontFormatException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}        


    }

    public void update() {
        long currentTime = System.currentTimeMillis();
        if (currentTime - lastUpdate >= 1000) {
            if (time > 0) {
                time--;
            }
            lastUpdate = currentTime;
        }
    }

    public void draw(Graphics2D g2) {
    	String text = "TIME:" + String.format("%03d", time);
        g2.setFont(arcadeFont);
        
        FontRenderContext frc = g2.getFontRenderContext();
        GlyphVector gv = arcadeFont.createGlyphVector(frc, text);
        Shape textShape = gv.getOutline(496, 48);
        
        // önce border çizimi (siyah kalın çizgi)
        g2.setColor(Color.BLACK);
        g2.setStroke(new BasicStroke(4)); // kalınlık
        g2.draw(textShape);
        
        // sonra içini doldur (beyaz)
        g2.setColor(Color.WHITE);
        g2.fill(textShape);
        
    }

}
