package items;

import main.GamePanel;

public class Hook extends Item{
	public Hook(int x,int y,GamePanel gp){
		super();
		this.x = x;
		this.y = y;
		this.gp = gp;
		type = ItemType.HOOK;
		image = tileSheet.getSubimage(8,62, 16, 16);
		
	}
   
}
