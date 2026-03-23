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
	
	public void increase(int n) {
		if(level + n > 100)
			throw new IllegalStateException("Impossible battery lvl");
		level+=n;
	}
	
	public void decrease(int n) {
		if(level - 1 < 0)
			throw new IllegalStateException("Impossible battery lvl");
		level-=n;
	}
	
	public int getLevel() {
		return level;
	}
}
