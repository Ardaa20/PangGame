package entity;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.Ellipse2D;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import main.GamePanel;
import main.KeyHandler;

public class Baloon extends Entity{
	GamePanel gp;
	KeyHandler keyH;
	BufferedImage imageSheet;
	public int dx = 2;
	double dy = -2;
	public double ddy = 0.15; // ivme 
	boolean didVerticalBounce;
	
	public Baloon(GamePanel gp ,int type,int x,int y){
		this.x = x;
		this.y = y;
		this.gp = gp;
		this.type = type; // balloon size
		try {
			BufferedImage raw = ImageIO.read(getClass().getResourceAsStream("/baloons.png"));
	        imageSheet = ImageChanger.makeTransparent(raw,0xFF804000);
		} catch (IOException e) {
			e.printStackTrace();
		}
		getPlayerImage();
		setDefaultValues();
		
	}
	public void getPlayerImage() {
		
		stay = imageSheet.getSubimage(1, 6, 48, 48);
		
		
	}
	public void setDefaultValues() {
		nextY = y;
		nextX = x;
		
		speed = 4;
		gravity = 2;
		
		
	}
	public void update() {
		int width  = gp.tileSize * (int)Math.pow(2, type);
	    int height = gp.tileSize * (int)Math.pow(2, type) - 3*(int)Math.pow(2, type);

	    int trialX = x + dx;
	    if (isCollision(trialX, y, width, height)) {
	        dx = -dx;
	        trialX = x;  
	    }
	    nextX = trialX;

	   
	    int trialY = y + (int)dy;
	    if (isCollision(nextX, trialY, width, height)) {	   
		    	
		        int bottomRow = (trialY + height - 1) / gp.tileSize - 1;
		        if (bottomRow >= gp.maxScreenRow) {
		            dy = -(6 + (type * (3/2)));
		        } else {
		        	dy = -dy;
		        }
	    		trialY = y;  
	    }
	    nextY = trialY;

        
        
 
        
        
        
        x = nextX;
        y = nextY;
        
        dy += ddy;
        
        
        
        
        
        
    }
	
	
	private boolean isCollision(int checkX, int checkY, int w, int h) {
	    int leftCol   = checkX / gp.tileSize - 1;
	    int rightCol  = (checkX + w - 1) / gp.tileSize - 1;
	    int topRow    = checkY / gp.tileSize - 1;
	    int bottomRow = (checkY + h - 1) / gp.tileSize - 1;

	    int maxCol = gp.maxScreenCol;
	    int maxRow = gp.maxScreenRow;

	    for (int col = leftCol; col <= rightCol; col++) {
	        for (int row = topRow; row <= bottomRow; row++) {
	            if (col < 0 || col >= maxCol || row < 0 || row >= maxRow) {
	                return true;
	            }
	            int tileNum = gp.tileM.mapTileNum[col][row];
	            if (gp.tileM.tiles[tileNum].collision) {
	                return true;
	            }
	        }
	    }
	    return false;
	}
	public void draw(Graphics2D g2) {
		g2.setColor(Color.red);
		//g2.fillRect(x, y, gp.tileSize, gp.tileSize); //Draw a rectangle
		
		BufferedImage image = stay;
		// debug oval hitbox
	    int width  = gp.tileSize * (int)Math.pow(2, type);
	    int height = (gp.tileSize * (int)Math.pow(2, type)) - 3*(int)Math.pow(2, type) ;
	    g2.setColor(Color.BLUE);
	    g2.drawOval(x, y, width, height);
		//g2.drawRect(x, y, gp.tileSize*(int)Math.pow(2,type), gp.tileSize*(int)Math.pow(2,type)/2-3*(int)Math.pow(2, type));
		g2.drawImage(image,x,y,gp.tileSize*(int)Math.pow(2,type)  , gp.tileSize*(int)Math.pow(2,type),null);
		
        	
        
    }
	public Ellipse2D getEllipseBounds() {
	    int width  = gp.tileSize * (int)Math.pow(2, type);
	    int height = gp.tileSize * (int)Math.pow(2, type) - 3*(int)Math.pow(2, type);
	    return new Ellipse2D.Double(x, y, width, height);
	}
}

