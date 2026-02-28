package animations;

import java.awt.image.BufferedImage;

public class PopAnimation extends Animation {
	int type;
    public PopAnimation(int x, int y,int type) {
        super(x, y, 5);
        this.type = type;
        frames = new BufferedImage[4];
        if(type == 0){
        	frames[0] = itemSheet.getSubimage(8, 652, 5, 5);
        	frames[1] = itemSheet.getSubimage(8, 652, 5, 5);
        	frames[2] = itemSheet.getSubimage(21, 652, 7, 6);
        	frames[3] = itemSheet.getSubimage(36, 651, 10, 8);
        }
        else if(type == 1){
        	frames[0] = itemSheet.getSubimage(8, 684, 16, 14);
        	frames[1] = itemSheet.getSubimage(32, 687, 9, 8);
        	frames[2] = itemSheet.getSubimage(49, 683, 15, 15);
        	frames[3] = itemSheet.getSubimage(72, 683, 16, 16);
        }
        else if(type == 2){
        	frames[0] = itemSheet.getSubimage(8, 725, 32, 26);
        	frames[1] = itemSheet.getSubimage(48, 728, 20, 15);
        	frames[2] = itemSheet.getSubimage(76, 725, 27, 26);
        	frames[3] = itemSheet.getSubimage(111, 723, 32, 30);
        }
        else if(type == 3){
        	frames[0] = itemSheet.getSubimage(8, 782, 48, 39);
        	frames[1] = itemSheet.getSubimage(64, 788, 28, 25);
        	frames[2] = itemSheet.getSubimage(100, 783, 41, 37);
        	frames[3] = itemSheet.getSubimage(149, 777, 48, 46);
        }
    }
}
