package tiles;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

import javax.imageio.ImageIO;

import entity.ImageChanger;
import main.GamePanel;

public class TileManager {
    GamePanel gp;
    BufferedImage tileSheet,backgroundSheet,foreground;
    public Tile[] tiles;
    public int[][] mapTileNum;
    public BufferedImage[] backgrounds;
    public int level = 1;
    public TileManager(GamePanel gp) {
        this.gp = gp;
        tiles = new Tile[10];
        mapTileNum = new int[gp.maxScreenCol][gp.maxScreenRow];
        backgrounds = new BufferedImage[3];
        loadTileSheet();
        defineTiles();
    }
    
    private void loadTileSheet() {
        try {
        	backgroundSheet = ImageIO.read(getClass().getResourceAsStream("/Backgrounds.png"));
            foreground = ImageIO.read(getClass().getResourceAsStream("/Foreground.png"));
            foreground = ImageChanger.makeTransparent(foreground, 0xFF918189); // 0xFF918189 for packground color
            tileSheet = ImageIO.read(getClass().getResourceAsStream("/Items_Weapons.png"));
            tileSheet = ImageChanger.makeTransparent(tileSheet, 0xFF679656);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    private void defineTiles() {
        tiles[0] = new Tile();
        tiles[0].collision = false;
        tiles[0].image = null;
        
        // horizontal
        // 1 size block
        tiles[1] = new Tile();
        tiles[1].image = tileSheet.getSubimage(24,523, 8, 8);
        tiles[1].collision = true;
        // 2 size block
        tiles[2] = new Tile();
        tiles[2].image = tileSheet.getSubimage(32,555, 16, 8);
        tiles[2].collision = true;
        // 3 size block
        tiles[3] = new Tile();
        tiles[3].image = tileSheet.getSubimage(40,587, 24, 8);
        tiles[3].collision = true;
        // 4 size block
        tiles[4] = new Tile();
        tiles[4].image = tileSheet.getSubimage(48,619, 32, 8);
        tiles[4].collision = true;
        
        // Vertical
        //3 size block
        tiles[5] = new Tile();
        tiles[5].image = tileSheet.getSubimage(24,475, 8, 24);
        tiles[5].collision = true;
        
        // 4 size block
        tiles[6] = new Tile();
        tiles[6].image = tileSheet.getSubimage(118,467, 8, 32);
        tiles[6].collision = true;
        
        //Ladder
        tiles[7] = new Tile();
        tiles[7].image = tileSheet.getSubimage(160, 142, 22, 16);
        tiles[7].climbable = true;
        
        // invis ladder
        tiles[8] = new Tile();
        tiles[8].image = null;
        tiles[8].climbable = true;
        
        // invis block
        tiles[9] = new Tile();
        tiles[9].collision = true;
        tiles[9].image = null;
        
        
        backgrounds[0] = backgroundSheet.getSubimage(8, 3248, 384, 208);
        backgrounds[1] = backgroundSheet.getSubimage(400, 224, 384, 208);
        backgrounds[2] = backgroundSheet.getSubimage(8, 1952, 384, 208);
        
        
    }
    
    public void drawTiles(Graphics2D g2, int offsetX, int offsetY) {
        int ts = gp.tileSize;
        for (int col = 0; col < gp.maxScreenCol; col++) {
            for (int row = 0; row < gp.maxScreenRow; row++) {
                int idx = mapTileNum[col][row];
                int x = offsetX + col * ts;
                int y = offsetY + row * ts;
                if (idx == 2) {
                    g2.drawImage(tiles[2].image, x, y, ts * 2, ts, null); // 2 tile genişlikte çiz
                } 
                else if (idx == 3) {
                    g2.drawImage(tiles[3].image, x, y, ts * 3, ts, null);
                }
                else if (idx == 4) {
                    g2.drawImage(tiles[4].image, x, y, ts * 4, ts, null);
                }
                else if (idx == 5) {
                    g2.drawImage(tiles[5].image, x, y, ts, ts * 3, null);
                }
                else if (idx == 6) {
                    g2.drawImage(tiles[6].image, x, y, ts, ts * 4, null);
                }
                //Ladder
                else if (idx == 7) {
                    g2.drawImage(tiles[7].image, x, y, ts * 3, ts * 2, null); 
                }
                else if (tiles[idx].image != null) {
                    g2.drawImage(tiles[idx].image, x, y, ts, ts, null);
                }
                
            }
        }
        /*
        // DEBUG: Çarpışma hücreleri - kareli desen kırmızı/mavi
        for (int col = 0; col < gp.maxScreenCol; col++) {
            for (int row = 0; row < gp.maxScreenRow; row++) {
                    int x = offsetX + col * ts;
                    int y = offsetY + row * ts;

                    // Checker desen: sıra/pariteye göre renk seç
                    if ((col + row) % 2 == 0) {
                        g2.setColor(new Color(255, 0, 0, 80)); // kırmızı
                    } else {
                        g2.setColor(new Color(0, 0, 255, 80)); // mavi
                    }

                    g2.fillRect(x, y, ts, ts);
            }
        }
        */
    }
    

    public void loadMap(File file) {
    	try {
    		BufferedReader br = new BufferedReader(new FileReader(file));

    		int row = 0;
    		while (row < gp.maxScreenRow) {
    		    String line = br.readLine();
    		    String[] numbers = line.split(" ");
    		    
    		    for (int col = 0; col < gp.maxScreenCol; col++) {
    		        int num = Integer.parseInt(numbers[col]);
    		        mapTileNum[col][row] = num;
    		    }

    		    row++;
    		}
    		br.close();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
        
        
    }

    public void draw(Graphics2D g2) {
    	g2.drawImage(backgrounds[level-1],0, 0, gp.screenWidth, gp.screenHeight,null);
    	//g2.drawImage(foreground .getSubimage(8, 1772, 384, 208),0, 0, gp.screenWidth, gp.screenHeight,null); //DEBUG İÇİN TOP HİTBOX

        drawTiles(g2, 16, 16);
        
    }
}
