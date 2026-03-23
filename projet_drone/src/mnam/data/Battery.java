package mnam.data;

public class Battery {
	private int level;
	
	public Battery() {
		level = 100;
	}
	
	public void set(int n) {
		if(n < 0 || n > 100)
			throw new IllegalArgumentException("Battery level must be between 0 and 100");
		level = n;
	}
	
	public void increase() {
		if(level + 1 > 100)
			throw new IllegalStateException("Battery level already at 100");
		level++;
	}
	
	public void decrease() {
		if(level - 1 < 0)
			throw new IllegalStateException("Battery level already at 0");
		level--;
	}
	
	public int getLevel() {
		return level;
	}
	
	public void fill() {
		level = 100;
	}
}
