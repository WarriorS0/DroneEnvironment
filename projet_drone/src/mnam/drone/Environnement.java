package mnam.drone;

import mnam.data.Cell;
import java.util.Random;
import java.util.List;
import java.util.LinkedList;

public class Environnement {
	
	private Drone drone;
	private int zoneCount, maxX, maxY;
	private List<Cell> cells;
	public Random r;
	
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
		
		r = new Random();
	}
	
	public void set(Drone drone) {
		this.drone = drone;
	}
	
	public int zoneOf(Cell c) {
		int num_case=c.getX()+1+(maxX+1)*(c.getY()+1);
		int nb_case=(maxX+1)*(maxY+1);
		return num_case/(nb_case/zoneCount)+1;
	}
	
	public Cell getCell(int posX, int posY) {
		for(int i=0; i<cells.size(); i++) {
			Cell c = cells.get(i);
			if(c.getX() == posX && c.getY() == posY)
				return c;
		}
		//throw new IllegalArgumentException("Positions are invalid");
		return null;
	}
	
	public List<Cell> accessible(Cell c) {
		List<Cell> c_l = new LinkedList<Cell>();
		
		Cell d;
		d = getCell(c.getX()-1, c.getY());
		if(d != null)
			c_l.add(d);
		d = getCell(c.getX()+1, c.getY());
		if(d != null)
			c_l.add(d);
		d = getCell(c.getX(), c.getY()-1);
		if(d != null)
			c_l.add(d);
		d = getCell(c.getX(), c.getY()+1);
		if(d != null)
			c_l.add(d);
		return c_l;
	}
	
	public List<Cell> getNextSafeCell(Cell c) {
		List<Cell> safe = new LinkedList<Cell>();
		List<Cell> access = accessible(c);
		for(int i=0; i<access.size(); i++) {
			Cell cell = access.get(i);
			if(!cell.isDanger())
				safe.add(cell);
		}
		return safe;
	}
	
	public Cell getNextCell(Cell c) {
		
		List<Cell> access = accessible(c);
		return access.get(r.nextInt(access.size()));
	}
}
