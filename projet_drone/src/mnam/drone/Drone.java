package mnam.drone;

import java.util.LinkedList;
import java.util.List;

import mnam.data.Cellule;

public class Drone {
	
	private Environnement env;
	private int battery, obstacle_distance;
	private boolean docked, airborne, crashed;
	private List<Integer> visZones;
	private Cellule pos, base;
	
	public Drone(Environnement env) {
		this.pos = new Cellule();
		this.base = new Cellule();
		this.env = env;
		this.visZones = new LinkedList<Integer>();
		this.battery = 100;
	}
	
	
}
