package animations;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import entity.ImageChanger;

public class Animation {
	protected int x, y;
    protected BufferedImage[] frames;
    protected int frameIndex = 0;
    protected int delayCounter = 0;
    protected int frameDelay = 5;
    protected boolean finished = false;
    BufferedImage itemSheet;

    public Animation(int x, int y, int frameDelay) {
        this.x = x;
        this.y = y;
        this.frameDelay = frameDelay;
        try {
        	itemSheet = ImageIO.read(getClass().getResourceAsStream("/Items_Weapons.png"));
        	itemSheet = ImageChanger.makeTransparent(itemSheet, 0xFF679656);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void update() {
        delayCounter++;
        if (delayCounter >= frameDelay) {
            delayCounter = 0;
            frameIndex++;
            if (frameIndex >= frames.length) {
                finished = true;
            }
        }
    }

    public void draw(Graphics2D g2) {
        if (!finished && frameIndex < frames.length) {
            g2.drawImage(frames[frameIndex], x, y,frames[frameIndex].getWidth()*2,frames[frameIndex].getHeight()*2, null);
        }
    }

    public boolean isFinished() {
        return finished;
    }
}
