package mnam.drone;

import mnam.data.Cell;
import java.util.Random;
import java.util.List;
import java.util.LinkedList;

public class Environnement {
	
	private Drone drone;
	private int zoneCount, maxX, maxY;
	private List<Cell> cells;
	
	public Environnement(int maxX, int maxY, int zoneCount) {
		this.maxX = maxX;
		this.maxY = maxY;
		this.zoneCount = zoneCount;
		this.cells = new LinkedList<Cell>();
		for(int x=0; x<= maxX; x++) {
			for(int y=0; y<=maxY; y++) {
				cells.add(new Cell(x,y));
			}
		}
	}
	
	public int zoneOf(int posX, int posY) {
		return 0;
	}
	
	public Cell getCell(int posX, int posY) {
		for(int i=0; i<cells.size(); i++) {
			Cell c = cells.get(i);
			if(c.getX() == posX && c.getY() == posY)
				return c;
		}
		throw new IllegalArgumentException("Positions are invalid");
	}
	
	public Cell getNextCell(Cell c) {
		
		return new Cell();
	}
}
