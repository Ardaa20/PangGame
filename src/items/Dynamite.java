package items;

import main.GamePanel;

public class Dynamite extends Item{
	public Dynamite(int x,int y,GamePanel gp){
		super();
		this.x = x;
		this.y = y;
		this.gp = gp;
		type = ItemType.DYNAMİTE;
		image = tileSheet.getSubimage(111,102, 16, 16);
	}
}
