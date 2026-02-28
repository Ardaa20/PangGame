package items;

import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import entity.ImageChanger;
import main.GamePanel;

public class Item {
	public GamePanel gp;
	public ItemType type;
	public int x,y,nextX,nextY;
	int gravity = 2;
	public BufferedImage image;
	BufferedImage tileSheet;
	public boolean isFalling = true;
	public Item(){
		try {
            tileSheet = ImageIO.read(getClass().getResourceAsStream("/Items_Weapons.png"));
            tileSheet = ImageChanger.makeTransparent(tileSheet, 0xFF679656);
        } catch (IOException e) {
            e.printStackTrace();
        }
	}
	public boolean hasHitSomeThing() {
		int width  = 32;
		int height = 32;
		if(y > (752-height)-1) return true;
		int bottomLeftX = (x + 1) / gp.tileSize - 1;
	    int bottomRightX = (x + width - 1) / gp.tileSize - 1;
	    int bottomY = (y + height - 1) / gp.tileSize - 1;
        if (bottomY >= gp.maxScreenRow) {
        	return true;
        }
	    int tileNum1 = gp.tileM.mapTileNum[bottomLeftX][bottomY];
	    int tileNum2 = gp.tileM.mapTileNum[bottomRightX][bottomY];
	    if(gp.tileM.tiles[tileNum1].collision) return true;
	    if(gp.tileM.tiles[tileNum2].collision) return true;
		return false;
    }
	public void update() {
        if (isFalling) {
        	y += gravity;
            isFalling = !hasHitSomeThing();
        }
    }
	public void draw(Graphics2D g2) {
        g2.drawImage(image, x, y,32,32, null);
    }
	public Rectangle getBounds() {
		return new Rectangle(x,y,32,32);
	}
}
