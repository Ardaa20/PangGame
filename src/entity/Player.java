package entity;

import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;
import main.GamePanel;
import main.KeyHandler;


public class Player extends Entity {

	GamePanel gp;
	KeyHandler keyH;
	BufferedImage imageSheet;
	boolean isClimbing = false;
	public int life = 4;
	public Player(GamePanel gp , KeyHandler kh){
		this.gp = gp;
		this.keyH = kh;
		try {
			BufferedImage raw = ImageIO.read(getClass().getResourceAsStream("/player.png"));
	        imageSheet = ImageChanger.makeTransparent(raw,0xFF00FF00); // yeşil arka planı siliyoruz
		} catch (IOException e) {
			e.printStackTrace();
		}
		direction = "down";
		getPlayerImage();
		setDefaultValues();
		
		
	}
	public void getPlayerImage() {
		
		
		right = new BufferedImage[5]; 
		right[0] = imageSheet.getSubimage(10, 2, 32, 32);
		right[1] = imageSheet.getSubimage(44, 2, 32, 32);
		right[2] = imageSheet.getSubimage(78, 2, 32, 32);
		right[3] = imageSheet.getSubimage(112, 2, 32, 32);
		right[4] = imageSheet.getSubimage(146, 2, 32, 32);
		
		up = new BufferedImage[5];
		up[0] = imageSheet.getSubimage(10, 36, 32, 32);
		up[1] = imageSheet.getSubimage(44, 36, 32, 32);
		up[2] = imageSheet.getSubimage(78, 36, 32, 32);
		up[3] = imageSheet.getSubimage(112, 36, 32, 32);
		
		stay = imageSheet.getSubimage(10, 112, 32, 32);
		
		climb = new BufferedImage[1];
		climb[0] = imageSheet.getSubimage(45, 78, 32, 32);
		
	}
	public void setDefaultValues() {
		nextY = 300;
		nextX = 100;
		x = 100;
		y = 300;
		speed = 4;
		
		gravity = 4;
		
		
	}
	public void update() {
		
		int characterWidth = gp.tileSize * 4;
		int characterHeight = gp.tileSize * 4;
		
		// gravity and collision control
		if(!isClimbing) {
			
			nextY += gravity;
			
			
			int bottomLeftX = x;
			int bottomLeftY = nextY + characterHeight - 1;
			
			
			int bottomRightX = x + characterWidth - 1;

			int startCol = bottomLeftX / gp.tileSize - 1;
			int endCol = bottomRightX / gp.tileSize - 1;
			int row = bottomLeftY / gp.tileSize - 1; // Alt satır
			
			
			for (int col = startCol; col <= endCol; col++) {
				if (col >= 0 && col < gp.maxScreenCol && row >= 0 && row < gp.maxScreenRow) {
					boolean collision = gp.tileM.tiles[gp.tileM.mapTileNum[col][row]].collision;
					if (collision) {
						nextY = y;
						break;
					}
					if(gp.tileM.tiles[gp.tileM.mapTileNum[col][row]].climbable) {
						nextY = y;
						break;
					}
				}
			}
			
			if(nextY >= gp.screenHeight - (78) || nextY < (16)) nextY = y; // 78 because of adittion of gravity
			y = nextY;
			
		}
		else {
			
		}
		
		
		

		
		
        if(keyH.upPressed) {
        	if(isClimbable()) {
        		isClimbing = true;
        		nextY -= speed;
        		direction = "up";
        	}
        }
        else if(keyH.downPressed) {
        	if(isClimbable()) {
        		isClimbing = true;
        		nextY += speed;
        		direction = "up";
        		
        	}
        }
        else if(keyH.rightPressed) {
            nextX += speed;
            direction = "right";
        }
        else if(keyH.leftPressed) {
        	
            nextX -= speed;
            direction = "left";
        }
        else {
        	if (isClimbing) {
        		direction = "climbStay";
			}else {
				
				direction = "stay";
			}
        }
        
        int nextBottomY = nextY + characterHeight -1;
        int nextTopY = nextY + 8;
        int nextLeftX = nextX + 8;
        int nextRightX = nextX + characterWidth - 1;
        
        int leftCol = nextLeftX / gp.tileSize - 1;
        int rightCol = nextRightX / gp.tileSize - 1;
        int topRow = nextTopY / gp.tileSize-1;
        int bottomRow = nextBottomY / gp.tileSize-1;
		
		// ==== SOL ÇARPIŞMA ====
		for (int row1 = topRow; row1 <= bottomRow; row1++) {
		    if (leftCol >= 0 && leftCol < gp.maxScreenCol && row1 >= 0 && row1 < gp.maxScreenRow) {
		        if (gp.tileM.tiles[gp.tileM.mapTileNum[leftCol][row1]].collision) {
		            nextX = x;
		            break;
		        }
		    }
		}

		// ==== SAĞ ÇARPIŞMA ====
		for (int row1 = topRow; row1 <= bottomRow; row1++) {
		    if (rightCol >= 0 && rightCol < gp.maxScreenCol && row1 >= 0 && row1 < gp.maxScreenRow) {
		        if (gp.tileM.tiles[gp.tileM.mapTileNum[rightCol][row1]].collision) {
		            nextX = x;
		            break;
		        }
		    }
		}
        
        
        
        
        if(nextX >= gp.screenWidth - (68)|| nextX < 8) nextX = x;
        if(nextY >= gp.screenHeight - (78) || nextY < (16)) nextY = y; // 78 because of adittion of gravity
        
        
        
        x = nextX;
        y = nextY;
        
        if(!isClimbable()) isClimbing = false;
        
        
        
        //USED FOR ANİMATİON
        
        if(spriteCounter >= 10) {
        	spriteRightNum++;
        	spriteUpNum++;
        	if(spriteRightNum >= 5) {
        		spriteRightNum = 0;
        	}
        	if(spriteUpNum >= 4) {
        		spriteUpNum = 0;
        	}
        	spriteCounter = 0;
        }
        spriteCounter++;
        
        
        
    }
	public boolean isClimbable() {
		int characterCenterX = x + (gp.tileSize * 2); // Ortadaki 4 bit (x ekseni)
	    int startY = y;
	    int endY = y + (gp.tileSize*4);
	    
	    int col = characterCenterX / gp.tileSize - 1;
	    int startRow = startY / gp.tileSize - 1;
	    int endRow = endY / gp.tileSize - 1;

	    
	    for (int row = startRow; row <= endRow; row++) {
	        if (col >= 0 && col < gp.maxScreenCol && row >= 0 && row < gp.maxScreenRow) {
	            if (gp.tileM.tiles[gp.tileM.mapTileNum[col][row]].climbable) {
	                return true;
	            }
	        }else {
	        	return false;
	        }
	    }
	    return false;
	}
	public void draw(Graphics2D g2) {
		//g2.setColor(Color.white);
		//g2.fillRect(x, y, gp.tileSize, gp.tileSize); //Draw a rectangle
		
		BufferedImage image = null;
		
		switch (direction) {
        case "up":
            image = up[spriteUpNum];
            break;
        case "down":
            image = up[spriteUpNum];
            break;
        case "right":
            image = right[spriteRightNum];
            break;
        case "left":
            image = ImageChanger.flipImageHorizontally(right[spriteRightNum]);
            break;
        case "climbStay":
        	image = climb[0];
        	break;
        case "stay":
        	image = stay;
        
    }
		
		g2.drawImage(image,x,y,gp.tileSize*4, gp.tileSize*4,null);
		
	}
	public Rectangle getBounds() {
		
		return new Rectangle(x + gp.tileSize,y,gp.tileSize*2,gp.tileSize*4);
	}

	
	
}
