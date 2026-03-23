package mnam.drone;

import mnam.data.Cell;

public class Environnement {
	
	private Drone drone;
	private int zoneCount, maxX, maxY;
	
	public Environnement(int maxX, int maxY, int zoneCount) {
		this.maxX = maxX;
		this.maxY = maxY;
		this.zoneCount = zoneCount;
	}
	
	public int zoneOf(int posX, int posY) {
		return 0;
	}
	
	public Cell getNextCell() {
		return new Cell();
	}
}
