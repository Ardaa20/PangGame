package main;

public class Score implements Comparable<Score>{

	private String name;
	
	private String date;
    private String time;
    private String score;
	
	public Score(String name,String date, String time, String score) {
		this.name = name;
		this.date = date;
		this.time = time;
		this.score = score;
	}
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public String getTime() {
		return time;
	}

	public void setTime(String time) {
		this.time = time;
	}

	public String getScore() {
		return score;
	}

	public void setScore(String score) {
		this.score = score;
	}

	@Override
	public int compareTo(Score o) {
		return Integer.parseInt(o.getScore()) - Integer.parseInt(this.getScore());
	}
	@Override
    public String toString() {
        return "Date: " + date + ", Time: " + time + ", Score: " + score;
    }

	

}
