package mnam.drone;

import mnam.data.Cell;
import java.util.Random;
import java.util.List;
import java.util.LinkedList;
import java.util.Map;
import java.util.HashMap;
import java.lang.Math;

public class Environnement {
	
	// private Drone drone;
	private int zoneCount, maxX, maxY;
	private Map<Integer, Cell> cells;
	private int baseX, baseY;
	public Random r;
	
	public Environnement(int maxX, int maxY, int zoneCount) {
		this.maxX = maxX;
		this.maxY = maxY;
		this.zoneCount = zoneCount;
		this.cells = new HashMap<Integer, Cell>();
		for(int x=0; x<= maxX; x++) {
			for(int y=0; y<=maxY; y++) {
				cells.put(y*(maxX+1)+x, new Cell(x,y));
			}
		}
		
		r = new Random();
	}
	
	/*
	public void set(Drone drone) {
		this.drone = drone;
	}
	*/
	public void setBaseCoords(int x, int y) {
    this.baseX = x;
    this.baseY = y;
	}

	public int getBaseX() { return baseX; }
	public int getBaseY() { return baseY; }

	public void setDanger(int x, int y) {
    Cell c = getCell(x, y);
    if (c != null) {
        c.setDanger(true); // Nécessite setDanger dans la classe Cell
    }
	}

	public void setZoneDanger(int x1, int y1, int x2, int y2){
		for(int i=Math.min(x1,x2);i<=Math.max(x1,x2);i++){
			for(int j=Math.min(y1,y2);j<=Math.max(y1,y2);j++){
				Cell c = getCell(i, j);
    			if (c != null) {
        			c.setDanger(true); // Nécessite setDanger dans la classe Cell
    			}
			}
		}
	}

	public void setDiagonaleDanger(int x1,int y1,int x2, int y2){
		int pas_x,pas_y;
		int dx = x2 - x1;
		int dy = y2 - y1;
		if(dx>0){
			pas_x=1;
		}
		else{pas_x=-1;}
		if(dy>0){
			pas_y=1;
		}
		else{pas_y=-1;}
		if(Math.abs(dx) != Math.abs(dy)){
			return;
		}
		for(int i=0;i<=x2-x1;i++){
			Cell c=getCell(x1 + i*pas_x, y1 + i*pas_y);
			if(c!=null){
				c.setDanger(true);
			}
		}
	}

	public int zoneOf(Cell c) {
    int sideCount = (int) Math.ceil(Math.sqrt(zoneCount));

    // Calcul de la taille d'une zone
    double zoneWidth = (double) (maxX + 1) / sideCount;
    double zoneHeight = (double) (maxY + 1) / sideCount;

    // Déterminer l'index de ligne et de colonne (0 à sideCount-1)
   	int row = (int) (c.getX() / zoneWidth); 
    int col = (int) (c.getY() / zoneHeight);

    // Sécurité pour ne pas dépasser l'index max (ex: si x == maxX)
    if (row >= sideCount) row = sideCount - 1;
    if (col >= sideCount) col = sideCount - 1;
    return (row * sideCount) + col + 1;
}


	public Cell getCell(int posX, int posY) {
		if(posX < 0 || posX > maxX || posY < 0 || posY > maxY)
			return null;
		return cells.get(posY*(maxX+1)+posX);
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

	public Cell getMax(){
		return new Cell(maxX,maxY);
	}
	public int getZoneCount(){
		return zoneCount;
	}
}
