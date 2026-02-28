package items;

import main.GamePanel;

public class LaserGun extends Item{
	public LaserGun(int x,int y,GamePanel gp){
		super();
		this.x = x;
		this.y = y;
		this.gp = gp;
		type = ItemType.LASERGUN;
		image = tileSheet.getSubimage(86,65, 16, 16);
	}
}
