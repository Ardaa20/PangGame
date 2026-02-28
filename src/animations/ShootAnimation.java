package animations;

import java.awt.image.BufferedImage;

public class ShootAnimation extends Animation {
    public ShootAnimation(int x, int y) {
        super(x, y, 5);
        frames = new BufferedImage[4];
       
        frames[0] = itemSheet.getSubimage(3, 264, 16, 16);
        frames[1] = itemSheet.getSubimage(19, 259, 16, 16);
        frames[2] = itemSheet.getSubimage(35, 260, 16, 16);
        frames[3] = itemSheet.getSubimage(60, 256, 16, 16);
       
    }
}