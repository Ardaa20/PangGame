package entity;

import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import main.GamePanel;
import main.KeyHandler;

public class Arrow extends Entity{

	GamePanel gp;
	KeyHandler keyH;
	BufferedImage imageSheet;
	public int type;
	public boolean stopHook = false;
	
	public Arrow(GamePanel gp , KeyHandler kh){
		this.gp = gp;
		this.keyH = kh;
		type = 1;
		try {
			BufferedImage raw = ImageIO.read(getClass().getResourceAsStream("/Items_Weapons.png"));
	        imageSheet = ImageChanger.makeTransparent(raw,0xFF679656);
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		getPlayerImage();
		setDefaultValues();
		
	}
	public void getPlayerImage() {
		
		// Up for Normal arrow
		up = new BufferedImage[70];
		up[0] = imageSheet.getSubimage(8, 1383, 9, 34);
		up[1] = imageSheet.getSubimage(25, 1381, 9, 36);
		up[2] = imageSheet.getSubimage(42, 1379, 9, 38);
		up[3] = imageSheet.getSubimage(59, 1376, 9, 41);
		up[4] = imageSheet.getSubimage(76 , 1374, 9, 43);
		up[5] = imageSheet.getSubimage(93, 1372, 9, 45);
		up[6] = imageSheet.getSubimage(110, 1370, 9, 47);
		up[7] = imageSheet.getSubimage(127, 1367, 9, 50);
		up[8] = imageSheet.getSubimage(144, 1365, 9, 52);
		up[9] = imageSheet.getSubimage(161, 1363, 9, 54);
		up[10] = imageSheet.getSubimage(178, 1361, 9, 56);
		up[11] = imageSheet.getSubimage(195, 1358, 9, 59);
		up[12] = imageSheet.getSubimage(212, 1356, 9, 61);
		up[13] = imageSheet.getSubimage(229, 1354, 9, 63);
		up[14] = imageSheet.getSubimage(246, 1352, 9, 65);
		up[15] = imageSheet.getSubimage(263, 1349, 9, 68);
		up[16] = imageSheet.getSubimage(280, 1347, 9, 70);
		up[17] = imageSheet.getSubimage(297, 1345, 9, 72);
		up[18] = imageSheet.getSubimage(314, 1343, 9, 74);
		up[19] = imageSheet.getSubimage(331, 1340, 9, 77);
		up[20] = imageSheet.getSubimage(348, 1338, 9, 79);
		up[21] = imageSheet.getSubimage(365, 1336, 9, 81);
		up[22] = imageSheet.getSubimage(382, 1334, 9, 83);
		
		up[23] = imageSheet.getSubimage(8, 1474, 9, 86);
		up[24] = imageSheet.getSubimage(25, 1472, 9, 88);
		up[25] = imageSheet.getSubimage(42, 1470, 9, 90);
		up[26] = imageSheet.getSubimage(59, 1468, 9, 92);
		up[27] = imageSheet.getSubimage(76 , 1465, 9, 95);
		up[28] = imageSheet.getSubimage(93, 1463, 9, 97);
		up[29] = imageSheet.getSubimage(110, 1461, 9, 99);
		up[30] = imageSheet.getSubimage(127, 1459, 9, 101);
		up[31] = imageSheet.getSubimage(144, 1456, 9, 104);
		up[32] = imageSheet.getSubimage(161, 1454, 9, 106);
		up[33] = imageSheet.getSubimage(178, 1452, 9, 108);
		up[34] = imageSheet.getSubimage(195, 1450, 9, 110);
		up[35] = imageSheet.getSubimage(212, 1447, 9, 113);
		up[36] = imageSheet.getSubimage(229, 1445, 9, 115);
		up[37] = imageSheet.getSubimage(246, 1443, 9, 117);
		up[38] = imageSheet.getSubimage(263, 1441, 9, 119);
		up[39] = imageSheet.getSubimage(280, 1438, 9, 122);
		up[40] = imageSheet.getSubimage(297, 1436, 9, 124);
		up[41] = imageSheet.getSubimage(314, 1434, 9, 126);
		up[42] = imageSheet.getSubimage(331, 1432, 9, 128);
		up[43] = imageSheet.getSubimage(348, 1429, 9, 131);
		up[44] = imageSheet.getSubimage(365, 1427, 9, 133);
		up[45] = imageSheet.getSubimage(382, 1425, 9, 135);
		
		
		up[46] = imageSheet.getSubimage(8, 1620, 9, 137);
		up[47] = imageSheet.getSubimage(25, 1617, 9, 140);
		up[48] = imageSheet.getSubimage(42, 1615, 9, 142);
		up[49] = imageSheet.getSubimage(59, 1613, 9, 144);
		up[50] = imageSheet.getSubimage(76 , 1611, 9, 146);
		up[51] = imageSheet.getSubimage(93, 1608, 9, 149);
		up[52] = imageSheet.getSubimage(110, 1606, 9, 151);
		up[53] = imageSheet.getSubimage(127, 1604, 9, 153);
		up[54] = imageSheet.getSubimage(144, 1602, 9, 155);
		up[55] = imageSheet.getSubimage(161, 1599, 9, 158);
		up[56] = imageSheet.getSubimage(178, 1597, 9, 160);
		up[57] = imageSheet.getSubimage(195, 1595, 9, 162);
		up[58] = imageSheet.getSubimage(212, 1593, 9, 164);
		up[59] = imageSheet.getSubimage(229, 1590, 9, 167);
		up[60] = imageSheet.getSubimage(246, 1588, 9, 169);
		up[61] = imageSheet.getSubimage(263, 1586, 9, 171);
		up[62] = imageSheet.getSubimage(280, 1584, 9, 173);
		up[63] = imageSheet.getSubimage(297, 1581, 9, 176);
		up[64] = imageSheet.getSubimage(314, 1579, 9, 178);
		up[65] = imageSheet.getSubimage(331, 1577, 9, 180);
		up[66] = imageSheet.getSubimage(348, 1575, 9, 182);
		up[67] = imageSheet.getSubimage(365, 1572, 9, 185);
		up[68] = imageSheet.getSubimage(382, 1570, 9, 187);
		up[69] = imageSheet.getSubimage(399, 1568, 9, 189);
		
		// Down for hook
		down = new BufferedImage[70];
		down[0] = imageSheet.getSubimage(8, 914, 9, 34);
		down[1] = imageSheet.getSubimage(25, 912, 9, 36);
		down[2] = imageSheet.getSubimage(42, 910, 9, 38);
		down[3] = imageSheet.getSubimage(59, 907, 9, 41);
		down[4] = imageSheet.getSubimage(76 , 905, 9, 43);
		down[5] = imageSheet.getSubimage(93, 903, 9, 45);
		down[6] = imageSheet.getSubimage(110, 901, 9, 47);
		down[7] = imageSheet.getSubimage(127, 898, 9, 50);
		down[8] = imageSheet.getSubimage(144, 896, 9, 52);
		down[9] = imageSheet.getSubimage(161, 894, 9, 54);
		down[10] = imageSheet.getSubimage(178, 892, 9, 56);
		down[11] = imageSheet.getSubimage(195, 889, 9, 59);
		down[12] = imageSheet.getSubimage(212, 887, 9, 61);
		down[13] = imageSheet.getSubimage(229, 885, 9, 63);
		down[14] = imageSheet.getSubimage(246, 883, 9, 65);
		down[15] = imageSheet.getSubimage(263, 880, 9, 68);
		down[16] = imageSheet.getSubimage(280, 878, 9, 70);
		down[17] = imageSheet.getSubimage(297, 876, 9, 72);
		down[18] = imageSheet.getSubimage(314, 874, 9, 74);
		down[19] = imageSheet.getSubimage(331, 871, 9, 77);
		down[20] = imageSheet.getSubimage(348, 869, 9, 79);
		down[21] = imageSheet.getSubimage(365, 867, 9, 81);
		down[22] = imageSheet.getSubimage(382, 865, 9, 83);

		down[23] = imageSheet.getSubimage(8, 1005, 9, 86);
		down[24] = imageSheet.getSubimage(25, 1003, 9, 88);
		down[25] = imageSheet.getSubimage(42, 1001, 9, 90);
		down[26] = imageSheet.getSubimage(59, 999, 9, 92);
		down[27] = imageSheet.getSubimage(76 , 996, 9, 95);
		down[28] = imageSheet.getSubimage(93, 994, 9, 97);
		down[29] = imageSheet.getSubimage(110, 992, 9, 99);
		down[30] = imageSheet.getSubimage(127, 990, 9, 101);
		down[31] = imageSheet.getSubimage(144, 987, 9, 104);
		down[32] = imageSheet.getSubimage(161, 985, 9, 106);
		down[33] = imageSheet.getSubimage(178, 983, 9, 108);
		down[34] = imageSheet.getSubimage(195, 981, 9, 110);
		down[35] = imageSheet.getSubimage(212, 978, 9, 113);
		down[36] = imageSheet.getSubimage(229, 976, 9, 115);
		down[37] = imageSheet.getSubimage(246, 974, 9, 117);
		down[38] = imageSheet.getSubimage(263, 972, 9, 119);
		down[39] = imageSheet.getSubimage(280, 969, 9, 122);
		down[40] = imageSheet.getSubimage(297, 967, 9, 124);
		down[41] = imageSheet.getSubimage(314, 965, 9, 126);
		down[42] = imageSheet.getSubimage(331, 963, 9, 128);
		down[43] = imageSheet.getSubimage(348, 960, 9, 131);
		down[44] = imageSheet.getSubimage(365, 958, 9, 133);
		down[45] = imageSheet.getSubimage(382, 956, 9, 135);

		down[46] = imageSheet.getSubimage(8, 1151, 9, 137);
		down[47] = imageSheet.getSubimage(25, 1148, 9, 140);
		down[48] = imageSheet.getSubimage(42, 1146, 9, 142);
		down[49] = imageSheet.getSubimage(59, 1144, 9, 144);
		down[50] = imageSheet.getSubimage(76 , 1142, 9, 146);
		down[51] = imageSheet.getSubimage(93, 1139, 9, 149);
		down[52] = imageSheet.getSubimage(110, 1137, 9, 151);
		down[53] = imageSheet.getSubimage(127, 1135, 9, 153);
		down[54] = imageSheet.getSubimage(144, 1133, 9, 155);
		down[55] = imageSheet.getSubimage(161, 1130, 9, 158);
		down[56] = imageSheet.getSubimage(178, 1128, 9, 160);
		down[57] = imageSheet.getSubimage(195, 1126, 9, 162);
		down[58] = imageSheet.getSubimage(212, 1124, 9, 164);
		down[59] = imageSheet.getSubimage(229, 1121, 9, 167);
		down[60] = imageSheet.getSubimage(246, 1119, 9, 169);
		down[61] = imageSheet.getSubimage(263, 1117, 9, 171);
		down[62] = imageSheet.getSubimage(280, 1115, 9, 173);
		down[63] = imageSheet.getSubimage(297, 1112, 9, 176);
		down[64] = imageSheet.getSubimage(314, 1110, 9, 178);
		down[65] = imageSheet.getSubimage(331, 1108, 9, 180);
		down[66] = imageSheet.getSubimage(348, 1106, 9, 182);
		down[67] = imageSheet.getSubimage(365, 1103, 9, 185);
		down[68] = imageSheet.getSubimage(382, 1101, 9, 187);
		
		down[69] = imageSheet.getSubimage(399, 1099, 9, 189);

		
		
	}
	public void setDefaultValues() {
		speed = 3;
	}
	boolean hookmax = false;
	public void update() {
        
        

        //USED FOR ANİMATİON
        
		if(spriteUpNum >= 69) {
			hookmax = true;
			spriteUpNum = 0;
		}
		spriteUpNum++;
        /*
        if(spriteCounter > 1) {
        	spriteCounter = 0;
        }
        spriteCounter++;
        */
        	
        
        
        if(spriteUpNum + 1 < up.length) {
        	y = y + (up[spriteUpNum].getHeight()*2 - up[spriteUpNum + 1].getHeight()*2);
        }
        
        
    }
	public void draw(Graphics2D g2) {
		
		BufferedImage image = null;

		if(type == 1) { // Normal Arrow
			System.out.println("1");
			image = up[spriteUpNum];
		}
		else if(stopHook) {
			image = down[69].getSubimage(0,0,9,down[spriteUpNum].getHeight());
			if(hookmax) {
				image = down[69].getSubimage(0,0,9,down[69].getHeight());
			}else {
				image = down[69].getSubimage(0,0,9,down[spriteUpNum].getHeight());
			}
		}
		else if(type == 2) { // Hook	
			System.out.println("2");
			image = down[spriteUpNum];
		}
		g2.drawImage(image,x,y,15, image.getHeight()*2,null);
		
	}
	public boolean hasHitSomething() {
		
		int width  = 15;

		if(y < (16)) return true;
		int topLeftX = (x + 1) / gp.tileSize - 1;
	    int topRightX = (x + width - 1) / gp.tileSize - 1;
	    int topY = y / gp.tileSize - 1;
	    int tileNum1 = gp.tileM.mapTileNum[topLeftX][topY];
	    int tileNum2 = gp.tileM.mapTileNum[topRightX][topY];
	    if(gp.tileM.tiles[tileNum1].collision) return true;
	    if(gp.tileM.tiles[tileNum2].collision) return true;
        
        
		return false;
	}
	
	public Rectangle getBounds() {
		int height;
		if(hookmax) {			
			height = down[69].getHeight()*2;
		}else {
			height = up[spriteUpNum].getHeight()*2;
		}
		return new Rectangle(x, y, 15, height);
		
	}
}
