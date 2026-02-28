package main;
import javax.imageio.ImageIO;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import animations.Animation;
import animations.PopAnimation;
import animations.ShootAnimation;
import entity.Arrow;
import entity.Baloon;
import entity.Player;
import items.DoubleArrow;
import items.Dynamite;
import items.Hook;
import items.Clock;
import items.Item;
import items.ItemType;
import items.LaserGun;
import tiles.TileManager;
import tiles.TimerA;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.desktop.UserSessionEvent;
import java.awt.geom.Area;
import java.awt.geom.Ellipse2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

public class GamePanel extends JPanel implements Runnable{

	
	final int originalTileSize = 8; //16x16
	final int scale = 2;
	
	public final int tileSize = originalTileSize * scale; //64x64
	public final int maxScreenCol = 46;
	public final int maxScreenRow = 24;
	
	
	
	public final int screenWidth = tileSize * maxScreenCol +32; // 768
	public final int screenHeight= tileSize * maxScreenRow +32;// 416
	
	
	//FPS 
	int FPS = 60;
	Sounds sound = new Sounds();
	public LevelManager levelM = new LevelManager(this);
	public TileManager tileM = new TileManager(this);
	KeyHandler keyH = new KeyHandler();
	Thread gameThread; // bununla run methodunu cagircaz
	Player player = new Player(this,keyH);
	TimerA timer = new TimerA(120);
	public InfoPanel infoPanel = new InfoPanel((this));
	public ArrayList<Animation> animations = new ArrayList<>();
	public ArrayList<Item> items = new ArrayList<>();
	public ArrayList<Arrow> arrows = new ArrayList<>();
	public ArrayList<Baloon> baloons = new ArrayList<>(levelM.getBaloonList());
	private int popCount = 0;
	private int poppedType = 0;
	public boolean invis = true;
	boolean baloonTimeStop = false;
	public int arrowCount = 1;
	public int arrowType = 1;
	public ItemType currentItemType = ItemType.NONE;
	BufferedImage background;
	
	public int levelPoint = 0;   
    private int timePoint = 0;       
    public int totalPoint = 0;      
    boolean inTransition = false;  
    private int transitionCounter = 0;     
	
	//Players position
	int playerX = 100;
	int playerY = 300;
	int playerSpeed = 4;
	
    public GamePanel() {
        this.setPreferredSize(new Dimension(screenWidth,screenHeight));
        this.setDoubleBuffered(true); // for better rendering
        
        this.setFocusable(true); // Bu satır, bileşenin klavyeden gelen olayları alabilmesi için odaklanabilir olmasını sağlar.
        this.addKeyListener(keyH);
        this.requestFocusInWindow();
        tileM.loadMap(levelM.getMapFile());
        
    }
    
    public void startGameThread() {
		gameThread = new Thread(this);
		gameThread.start();
	}
    
    public void stopGameThread() {
        gameThread = null;
    }
    public void fireArrow(int startX, int startY) {
    	animations.add(new ShootAnimation(player.x + 18, player.y - 18));
        Arrow arrow = new Arrow(this, keyH);
        
        arrow.x = startX - 15 / 2;
        arrow.y = startY + arrow.up[0].getHeight()*2;
        arrow.nextX = arrow.x;
        arrow.nextY = arrow.y + arrow.up[0].getHeight()*2;
        arrow.type = arrowType;
        arrows.add(arrow);
    }
    
    public long lastHitTime = System.nanoTime();
    public long lastStopTime = System.nanoTime();
    public long lastHookTime = System.nanoTime();
	@Override
	public void run() { // game loop core of the game
		
		double drawInterval = 1000000000 / FPS; // 0.01666 seconds çizilmesi gereken zaman aralığı
		double delta = 0;
		long lastTime = System.nanoTime();
		long currentTime;
		
		while(gameThread != null) {
			
			currentTime = System.nanoTime(); 
			delta += (currentTime - lastTime) / drawInterval; // fark 1 olunca deltaya atar altda da tekrar arttırır last time ı
			lastTime = currentTime;
			
			if(delta >= 1) {
				
				
				// 1) The working process is first we UPDATE coordinates characters stuff update();
				update();
				
				// 2) We DRAW the screen
				repaint();
				
				delta--;
				
			}

		}
	}
	
	public void update() {
		
		// Eğer şu anda seviye geçiş ara ekranındaysak, sadece sayaç artar:
        if (inTransition) {
            transitionCounter++;
            if (transitionCounter >= 5 * FPS) {
            	levelPoint = 0;
    			tileM.loadMap(levelM.getMapFile());
    			tileM.level = levelM.level;
    			baloons = new ArrayList<>(levelM.getBaloonList());
    			arrows = new ArrayList<Arrow>();
    			baloonTimeStop = false;
    			animations = new ArrayList<Animation>();
    			items = new ArrayList<Item>();
    			player.life = 4;
    			timer = new TimerA(120);
    			invis = true;
    			lastHitTime = System.nanoTime();
    			player.x = 100;
    			player.nextX = player.x;
    			player.y = 300;
    			player.nextY = player.y;
    			currentItemType = ItemType.NONE;
    			itemStateUpdate();
    			infoPanel.nextLevel();
    			inTransition = false;
            }
            return;
        }
		 player.update();
		 
		 for (int i = 0; i < arrows.size(); i++) {
			 	boolean isRemoved = false;
		        Arrow a = arrows.get(i);
		        
		        for (int j = 0; j < baloons.size(); j++) {
		            Baloon b = baloons.get(j);
		            
		            Ellipse2D baloonEllipse = b.getEllipseBounds();

		            
		            Area arrowArea = new Area(a.getBounds());
		            Area baloonArea = new Area(baloonEllipse);

		            arrowArea.intersect(baloonArea); // kesişim alanlarını alır eğer boşsa çarpmıyor demek

		            if (!arrowArea.isEmpty()) {
		            	
		            	animations.add(new PopAnimation(b.x , b.y ,b.type));
		            	arrows.remove(i);
		                i--;
		                popBaloon(j);
		                j--;
		                
		                isRemoved = true;
		                break;
		            }
		        }
		        
		        if(!a.stopHook) {
		        	a.update();
		        	if (a.hasHitSomething()) {
		        		if(a.type ==  2) {
		        			a.stopHook = true;
		        			lastHookTime = System.nanoTime();
		        		}
		        		else if(!isRemoved) {
		        			arrows.remove(i);
		        			i--;
		        		}
		        	}
		        }else {
		        	long currentTime = System.nanoTime();
			        double deltaHookDelta = (currentTime - lastHookTime) / (1000000000 / FPS);
			        if(deltaHookDelta >= 5*FPS) {
			        	arrows.remove(i);
	        			i--;
					}
		        }
		        
		    }
		 
		if (!baloonTimeStop) {
			 for (Baloon b : baloons) {
				 b.update();
			 }
		} 
		else {
		        long currentTime = System.nanoTime();
		        double timeStopDelta = (currentTime - lastStopTime) / (1000000000 / FPS);
		        if(timeStopDelta >= 5*FPS) {
					baloonTimeStop = false;
				}
		 }
		 
		 
		 
		 if (keyH.spacePressed) {
			 System.out.println("pressed");
			 if(arrows.size() < arrowCount) {
				 fireArrow(
						 player.x + this.tileSize*2,  // oyuncu ortası X
						 player.y - (this.tileSize*4 + 8)	
						 );
			 }
		        keyH.spacePressed = false;    
		}
		
		if(!invis) {
			
			 for (int j = 0; j < baloons.size(); j++) {
				 Baloon b = baloons.get(j);
				 
				 Ellipse2D baloonEllipse = b.getEllipseBounds();
				 
				 Area playerArea = new Area(player.getBounds());
				 Area baloonArea = new Area(baloonEllipse);
				 
				 playerArea.intersect(baloonArea);
				 
				 if(!playerArea.isEmpty()) {
					 player.life--;
					 System.out.println(player.life);
					 invis = true;
					 lastHitTime = System.nanoTime();
					 break;
				 }
				 
			 }
		 }
		for (int i = 0; i < items.size(); i++) {
		    Item item = items.get(i);
		    item.update();
		    Area playerArea = new Area(player.getBounds());
		    Area itemArea = new Area(item.getBounds());
		    playerArea.intersect(itemArea); // kesişim alanlarını alır eğer boşsa çarpmıyor demek
		    if(!playerArea.isEmpty()){
		    	if(item.type == ItemType.DOUBLEARROW || item.type == ItemType.LASERGUN || item.type == ItemType.HOOK) {
		    		infoPanel.itemImage = item.image;
		    		infoPanel.currentItem = item.type;
		    		currentItemType = item.type;
		    	}
		    	else {
		    		currentItemType = item.type;
		    	}
		    	items.remove(i);
		    	i--;
		    	
		    	itemStateUpdate();
		    }
		}
		
		for (Animation an : animations) {
			 an.update();
		}
		timer.update();
		if(baloons.isEmpty()) {
			nextLevel();
		}
		if(player.life <= 0 || timer.time <= 0) {
			System.out.println("Game ended");
			stopGameThread();
			((MainFramePang) SwingUtilities.getWindowAncestor(this)).endGame(totalPoint);
		}
		
		infoPanel.update();
	}
	private void itemStateUpdate() {
		if(currentItemType == ItemType.HOOK) {
			arrowCount = 1;
			arrowType = 2;
		}
		else if(currentItemType == ItemType.DOUBLEARROW) {
			arrowType = 1;
			arrowCount = 2;
		}
		// Here left
		else if(currentItemType == ItemType.LASERGUN) {
			arrowCount = 1;
			arrowType = 1;
		}
		else if(currentItemType == ItemType.DYNAMİTE) {
			// tersten gidiyoruz çünkü patlayıp yeni oluşanlar listenin sonuna ekleniyor biz onları es geçicez
		    for (int i = baloons.size() - 1; i >= 0; i--) {
		    	if(baloons.get(i).type > 0) {
		    		popBaloon(i);
		    	}
		    }
		}
		else if(currentItemType == ItemType.CLOCK) {
			baloonTimeStop = true;
			lastStopTime = System.nanoTime();
		}
		else{
			arrowCount = 1;
			arrowType = 1;
			infoPanel.currentItem = currentItemType;
		}

	}
	private void nextLevel() {
		levelM.level++;
		if(levelM.level >= 4) {
			System.out.println("You Won");
			sound.stop();
			stopGameThread();
			((MainFramePang) SwingUtilities.getWindowAncestor(this)).endGame(totalPoint);
		}
		else {
			inTransition = true;
			transitionCounter = 0;
			timePoint = timer.time * 40;
			totalPoint += timePoint;
			infoPanel.repaint();
		}
	}

	private void popBaloon(int baloonIndex){
	    Baloon b = baloons.get(baloonIndex);
	    int combo;
	    sound.setFile(2); 
	    sound.play();
	    if(poppedType == b.type) {
	    	popCount++;
	    	if(popCount == 2) {
	    		combo = 2;
	    	}
	    	else if(popCount == 3){
	    		combo = 4;
	    	}
	    	else if(popCount >= 4) {
	    		combo = 8;
	    	}
	    	else {
	    		combo = 1;
	    	}
	    }
	    else {
	    	combo = 1;
	    	popCount = 1;
	    	poppedType = b.type;
	    }
	    
	    switch (b.type) {
	        case 3:
	        	totalPoint += 50 * combo;  
	        	levelPoint += 50 * combo;  

	            break;
	        case 2:
	        	totalPoint += 100 * combo;  
	        	levelPoint += 100 * combo;  
	        	break;
	        case 1:
	        	totalPoint += 150 * combo; 
	        	levelPoint += 150 * combo;  

	            break;
	        case 0:
	            totalPoint += 200 * combo;
	            levelPoint += 200 * combo;
	            break;
	        default:
	            break;
	    }
	    
	    if (b.type > 0) {
	        int newType = b.type - 1;

	        // Sağ ve sol küçük balonlar oluştur
	        Baloon leftBaloon = new Baloon(this, newType,b.x,b.y);
	        if(levelM.difficulty == 4){
	        	leftBaloon.dx = -3;
    		    leftBaloon.ddy = 0.2;
	        }
	        else {
	        	leftBaloon.dx = -2; 
	        }

	        Baloon rightBaloon = new Baloon(this, newType,b.x + this.tileSize*(int)Math.pow(2, newType)/2,b.y);
	        
	        if(levelM.difficulty == 4){
	        	rightBaloon.dx = 3;
	        	rightBaloon.ddy = 0.2;
	        }
	        else {
	        	rightBaloon.dx = 2; 
	        }
	        
	        baloons.add(leftBaloon);
	        baloons.add(rightBaloon);
	    }
	    double randomNumber = Math.random();
	    if (randomNumber < 0.3) { // math random 0 ile 1 arası sayı verir
	        if(randomNumber < 0.06) {
	        	items.add(new Hook(b.x, b.y, this));
	        }
	        else if(randomNumber < 0.12) {
	        	items.add(new DoubleArrow(b.x, b.y, this));
	        }
	        else if(randomNumber < 0.18) {
	        	items.add(new Dynamite(b.x, b.y, this));
	        }
			else if(randomNumber < 0.24) {
				items.add(new Clock(b.x, b.y, this));
			}
			else if(randomNumber < 0.3) {
				items.add(new LaserGun(b.x, b.y, this));
			}
	    }
	    
	    baloons.remove(baloonIndex);
	    
	}
	public void paintComponent(Graphics g) { // graphics is a class that has many function to draw objects at screen
		super.paintComponent(g);
		
		Graphics2D g2 = (Graphics2D)g; // downcast to use better functions in 2D
		
		
		 if (inTransition) {

			 	g2.setColor(Color.BLACK);
	            g2.fillRect(0, 0, screenWidth, screenHeight);
	            Font arcadeFont = null;
	            try {
	    			arcadeFont = Font.createFont(Font.TRUETYPE_FONT, new File("arcade_game.ttf")).deriveFont(32f);
	    		} catch (FontFormatException e) {
	    			e.printStackTrace();
	    		} catch (IOException e) {
	    			e.printStackTrace();
	    		}
	            
	            g2.setFont(arcadeFont);
	            g2.setColor(Color.WHITE);

	            String line1 = "Level Point: " + levelPoint;
	            String line2 = "Time Bonus: " + timePoint;
	            String line3 = "Points Earned: " + (levelPoint+timePoint);
	            // Yüksekliklere göre dikey aralık hesabı
	            int y0 = screenHeight / 2 - 60;
	            int y1 = y0 + 40;
	            int y2 = y1 + 40;
	            int y3 = y2 + 40;
	            
	            
	            // Metinleri ortalayarak çizme fonksiyonu
	            drawCenteredString(g2, line1, screenWidth, y1);
	            if (transitionCounter >= 1 * FPS) {
	                drawCenteredString(g2, line2, screenWidth, y2);
	            }
	            
	            // 8) Satır 3 yalnızca cnt >= 4*FPS (4 saniye) sonra çizilsin
	            if (transitionCounter >= 2 * FPS) {
	                drawCenteredString(g2, line3, screenWidth, y3);
	            }
	            
	            
	            g2.dispose();
	            
	            return;
	        }
		tileM.draw(g2);
		for (Baloon b : baloons) {
			b.draw(g2);
		}
		for (Arrow a : arrows) {
			a.draw(g2); 
		}
		for (Item c : items) {
			c.draw(g2); 
		}
		for (Animation an : animations) {
			an.draw(g2);
		}
		if (!invis) {
	        player.draw(g2);
	    } else {
	        long currentTime = System.nanoTime();
	        double invisDelta = (currentTime - lastHitTime) / (1000000000 / FPS);
	        if ((invisDelta % 20) <= 10 && invisDelta <= FPS*2) {
	            player.draw(g2);
	        }
	        else if(invisDelta >= 2*FPS) {
				invis = false;
			}
	    }
		
		timer.draw(g2);
		g2.dispose(); //To save memory
		infoPanel.repaint();
		
	}
	private void drawCenteredString(Graphics2D g2, String text, int containerWidth, int yPosition) {
        Rectangle rect = new Rectangle(0, yPosition - 20, containerWidth, 40);
        int textWidth = g2.getFontMetrics().stringWidth(text);
        int x = (rect.width - textWidth) / 2;
        g2.drawString(text, x, yPosition);
    }
	
	
	
}
