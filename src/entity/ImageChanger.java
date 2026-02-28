package entity;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

public class ImageChanger {

    
    public static BufferedImage makeTransparent(BufferedImage img, int targetColor) {
        int w = img.getWidth();
        int h = img.getHeight();
        BufferedImage out = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);

        for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
                int pixel = img.getRGB(x, y);
                if (pixel == targetColor) {
                    out.setRGB(x, y, 0x00000000); // saydam
                } else {
                    out.setRGB(x, y, (pixel & 0x00FFFFFF) | 0xFF000000); // opak
                }
            }
        }

        return out;
    }
    public static BufferedImage flipImageHorizontally(BufferedImage img) {
        int w = img.getWidth();
        int h = img.getHeight();

        BufferedImage flipped = new BufferedImage(w, h, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = flipped.createGraphics();

        // X düzleminde yansıtma
        g.drawImage(img, 0, 0, w, h, w, 0, 0, h, null);
        g.dispose();

        return flipped;
    }
}