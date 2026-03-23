package mnam.data;

public class Cell {
	private int x, y;
	private boolean danger;
	
	public Cell() {}
	
	public Cell(int posX, int posY) {
		this.x = posX;
		this.y = posY;
	}
	
	public int getX() {
		return x;
	}
	
	public int getY() {
		return y;
	}
	
	public boolean isDanger() {
		return danger;
	}
	
	public boolean equals(Cell c) {
		return (this.x == c.getX() && this.y == c.getY());
	}
}
