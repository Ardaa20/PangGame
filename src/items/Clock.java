package items;

import main.GamePanel;

public class Clock extends Item{
	public Clock(int x,int y,GamePanel gp){
		super();
		this.x = x;
		this.y = y;
		this.gp = gp;
		type = ItemType.CLOCK;
		image = tileSheet.getSubimage(8,102, 16, 16);
	}
}
