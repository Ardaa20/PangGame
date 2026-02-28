// Singleton Sinif sadece bir tane nesnesi kendi icinde olusuyor yani butun her yerde ayni nesne kullaniliyor
package main;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class User{
	
    private static User user; // kendi icinde olsuturyoruz her yerde bu yuzden 1 obje oluyor

    private String name;
    private boolean loggedIn = false;
    private Difficulty difficulty = Difficulty.Novice;
    private List<Score> scores;
    

    private User() {
        scores = new ArrayList<>();
    }

    public Difficulty getDifficulty() {
		return difficulty;
	}

	public void setDifficulty(Difficulty difficulty) {
		this.difficulty = difficulty;
	}

	public static User getInstance() {
        if (user == null) {
        	user = new User();
        }
        return user;
    }

    public void login(String name) {
        this.name = name;
        this.loggedIn = true;
    }

    public void logout() {
        this.name = null;
        this.loggedIn = false;
        scores.clear();
    }

    public boolean isLoggedIn() {
        return loggedIn;
    }

    public String getName() {
        return name;
    }
    
    public void addScore(Score score) {
        scores.add(score);
    }

	public List<Score> getScores() {
        return scores;
    }

	public String showInfo() {
		if (scores.isEmpty()) return "No scores yet.";

	    Collections.sort(scores);

	    String result = "Scores of " + name + ":\n";
	    for (Score s : scores) {
	        result += s + "\n";
	    }

	    return result;
	}
	
}
