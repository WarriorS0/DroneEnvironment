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
		this.pos = env.getCell(0, 0);
		this.base = env.getCell(0, 0);
		this.env = env;
		this.visZones = new LinkedList<Integer>();
		this.battery = new Battery();
		
		// update visZones with zoneOf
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
		if(pos.isDanger())
			obstacle_distance = 0;
		else
			obstacle_distance = 2;
	}
	
	public void move_step() {
		Cell next = env.getNextCell(pos);
	}
}
