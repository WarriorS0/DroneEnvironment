package mnam.data;

public class Cell {
	private int x, y;
	private boolean danger=false;
	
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
	
	public void setDanger(boolean danger){
		this.danger=danger;
	}

	public boolean isDanger() {
		return danger;
	}
	
	public boolean equals(Cell c) {
		return (this.x == c.getX() && this.y == c.getY());
	}
}
