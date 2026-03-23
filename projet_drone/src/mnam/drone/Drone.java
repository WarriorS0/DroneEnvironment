package mnam.drone;

import java.util.LinkedList;
import java.util.List;

import mnam.data.Cell;
import mnam.data.Battery;

public class Drone {
	
	private Environnement env;
	private int obstacle_distance;
	private boolean docked, airborne, crashed;
	private List<Integer> visZones;
	private Cell pos, base;
	private Battery battery;
	
	public Drone(Environnement env) {
		this.pos = new Cell();
		this.base = new Cell();
		this.env = env;
		this.visZones = new LinkedList<Integer>();
		this.battery = new Battery();
		
		// update visZones
	}
	
	public void takeoff_cmd() {
		
		// Preconditions
		if(crashed)
			throw new IllegalStateException("Takeoff impossible: Drone is crashed");
		if(airborne)
			throw new IllegalStateException("Takeoff impossible: Drone is in the air");
		if(docked)
			throw new IllegalStateException("Takeoff impossible: Drone is docked");
		if(battery.getLevel() == 0)
			throw new IllegalStateException("Takeoff impossible: no battery");
		
		airborne = true;
		// update obstacle_distance
	}
	
	public void move_step() {
		Cell next = env.getNextCell();
	}
}
