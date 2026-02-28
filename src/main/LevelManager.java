package main;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

import entity.Baloon;

public class LevelManager {
	File mapList[] = new File[3];
	File ballList[] = new File[3];
	int level = 1; 
	int difficulty;
	GamePanel gp;
	LevelManager(GamePanel gp){
		this.gp = gp;
		mapList[0] = new File("map1.txt");
		mapList[1] = new File("map2.txt");
		mapList[2] = new File("map3.txt");
		
		ballList[0] = new File("ball1.txt");
		ballList[1] = new File("ball2.txt");
		ballList[2] = new File("ball3.txt");
		
		this.difficulty = User.getInstance().getDifficulty().returnDiffIndex();
		
	}
	
	public ArrayList<Baloon> getBaloonList(){
		ArrayList<Baloon> baloons = new ArrayList<>();
		try {
    		BufferedReader br = new BufferedReader(new FileReader(ballList[level-1]));
    		
    		int row = 0;
    		while (row < difficulty && row != 3) {
    		    String line = br.readLine();
    		    String[] numbers = line.split(" ");
    		    Baloon b = new Baloon(gp,Integer.parseInt( numbers[0]), Integer.parseInt( numbers[1]), Integer.parseInt( numbers[2]));
    		    if(difficulty == 4) {
    		    	b.dx = 3;
    		    	b.ddy = 0.2;
    		    }
    		    baloons.add(b);
    		    row++;
    		}
    		br.close();
			
		} catch (NumberFormatException | IOException e) {
			e.printStackTrace();
		}
		return baloons;
	}
	
	public File getMapFile() {
		return mapList[level-1];
	}
	
}
