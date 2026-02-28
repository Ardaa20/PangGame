package items;

import main.GamePanel;

public class DoubleArrow extends Item{
	public DoubleArrow(int x,int y,GamePanel gp){
		super();
		this.x = x;
		this.y = y;
		this.gp = gp;
		type = ItemType.DOUBLEARROW;
		image = tileSheet.getSubimage(47,62, 16, 16);
	}
	
}
