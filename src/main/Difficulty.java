package main;

public enum Difficulty {
	Novice(1),
	Intermediate(2),
	Advanced(3),
	Extreme(4);
	
	int diff;
	Difficulty(int i) {
		diff = i;
	}
	public int returnDiffIndex() {
		return diff;
	}
}
