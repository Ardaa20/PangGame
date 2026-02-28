package entity;

import java.awt.image.BufferedImage;

public class Entity {
	public int type;
	public int x,y,nextX,nextY;
	public int speed;
	 public BufferedImage[] up;
	 public BufferedImage[] down;
	 public BufferedImage[] right;
	 public BufferedImage stay;
	 public BufferedImage[] climb;
	 boolean falling;
	 int gravity;
	 public String direction;
	 public int spriteRightNum = 0;
	 public int spriteUpNum = 0;
	 public int spriteCounter = 0; // Hangi karede olduğumuzu tutar
	 
}

