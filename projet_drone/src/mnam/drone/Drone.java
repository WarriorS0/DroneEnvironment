package mnam.drone;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import mnam.data.Cell;
import mnam.data.Battery;

public class Drone {
	
	public Environnement env;
	private int obstacle_distance;
	private boolean docked, airborne, crashed;
	private List<Integer> visZones;
	private Cell pos, base;
	private Battery battery;
	public int proba_crash;
	
	public Drone(Environnement env) {
		this.pos = env.getCell(env.getBaseX(), env.getBaseY());
		this.base = this.pos;
		this.env = env;
		this.visZones = new LinkedList<Integer>();
		this.battery = new Battery();
		
		// update visZones with zoneOf
		visZones.add(env.zoneOf(pos));
	}
	
	private void add_visZone(Cell c) {
		int zone = env.zoneOf(c);
		if(!visZones.contains(zone))
			visZones.add(zone);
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
		if(pos.isDanger()){
			boolean crash=try_crash();
			if(crash){
				return;
			}
			else{
				obstacle_distance=2;
			}
		}
	}
	
	public void move_step(Cell next) {
		pos = next;
		battery.decrease(1);
		
		if(pos.isDanger()){
			boolean crash=try_crash();
			if(crash){
				return;
			}
			else{
				obstacle_distance=2;
			}
		}
		else
			obstacle_distance = 2;

		add_visZone(pos);
	}
	
	public void avoid_maneuver(Cell next) {
		if(crashed)
			throw new IllegalStateException("Impossible maneuver: Drone is crashed");
		if(!airborne)
			throw new IllegalStateException("Impossible maneuver: Drone isn't in the air");
		if(docked)
			throw new IllegalStateException("Impossible maneuver: Drone is docked");
		if(battery.getLevel() <= 1)
			throw new IllegalStateException("Impossible maneuver: Baterry level must be > 1");
		
//		List<Cell> safe = env.getNextSafeCell(pos);
//		
//		// At least 1 safe cell
//		if(safe.size() > 0) {
//			Cell new_c = safe.get(env.r.nextInt(safe.size()));
//			pos = new_c;
//			battery.decrease(2);
//			add_visZone(pos);
//			obstacle_distance = 2;
//		} else {
//			move_step();
//		}
		
		move_step(next);
		battery.decrease(1);
	}
	
	public void return_home() {
		if(crashed)
			throw new IllegalStateException("Impossible return_home: Drone is crashed");
		if(!airborne)
			throw new IllegalStateException("Impossible return_home: Drone isn't in the air");
		if(docked)
			throw new IllegalStateException("Impossible return_home: Drone is docked");
		if(battery.getLevel() < 1)
			throw new IllegalStateException("Impossible return_home: Baterry level must be > 0");
		
		int nextX = pos.getX();
		int nextY = pos.getY();
		if(pos.getX() < base.getX())
			nextX = pos.getX()+1;
		if(pos.getX() > base.getX())
			nextX = pos.getX()-1;
		if(pos.getY() < base.getY())
			nextY = pos.getY()+1;
		if(pos.getY() > base.getY())
			nextY = pos.getY()-1;
		
		pos = env.getCell(nextX, nextY);
		battery.decrease(1);
		add_visZone(pos);
		
		if(pos.isDanger()){
			boolean crash=try_crash();
			if(crash){
				return;
			}
			else{
				obstacle_distance=2;
			}
		}
	}
	
	public void dock_cmd() {
		if(crashed)
			throw new IllegalStateException("Impossible docking: Drone is crashed");
		if(!airborne)
			throw new IllegalStateException("Impossible docking: Drone isn't in the air");
		if(docked)
			throw new IllegalStateException("Impossible docking: Drone is already docked");
		if(pos != base)
			throw new IllegalStateException("Impossible docking: Drone must be at the base");
		
		docked = true;
		airborne = false;
	}
	
	public void undock_cmd() {
		if(crashed)
			throw new IllegalStateException("Impossible undocking: Drone is crashed");
		if(airborne)
			throw new IllegalStateException("Impossible undocking: Drone is in the air");
		if(!docked)
			throw new IllegalStateException("Impossible undocking: Drone isn't docked");
		if(battery.getLevel() == 0)
			throw new IllegalStateException("Impossible undocking: Battery must be strictly positive");
	
		docked = false;
		airborne = true;
	}
	
	public void charge_step() {
		if(crashed)
			throw new IllegalStateException("Impossible charging: Drone is crashed");
		if(!docked)
			throw new IllegalStateException("Impossible charging: Drone isn't docked");
		
		if(battery.getLevel() <= 95)
			battery.increase(5);
		else
			battery.set(100);
	}
	
	public void emergency_stop() {
		crashed = true;
		airborne = false;
		docked = false;
		obstacle_distance = 0;
	}

	public boolean try_crash(){
        Random r = new Random();
        int val = r.nextInt(100);
        int chance = Math.max(0, Math.min(100, proba_crash));
        if(val < chance){
            crashed = true;
            airborne = false;
            docked = false;
            obstacle_distance = 0;
		}
		return false;
	}
	
	public boolean docked() {
		return docked;
	}
	
	public boolean airborne() {
		return airborne;
	}
	
	public boolean crashed() {
		return crashed;
	}
	
	public Cell getPos() {
		return pos;
	}

	public Cell getBase(){
		return base;
	}
	
	public Battery battery() {
		return battery;
	}

	public void display(){
		int sideCount = (int) Math.ceil(Math.sqrt(env.getZoneCount()));
	for(int i=0;i<=this.env.getMax().getX();i++){
		for (int j=0;j<=this.env.getMax().getY();j++){
			Cell currentCell = env.getCell(i, j);
            int currentZone = env.zoneOf(currentCell);
			if((i==base.getX())&&(j==base.getY()) && pos != base){
				System.out.print("🏠");
			}
			else if(i == pos.getX() && j == pos.getY()) {
				if(crashed)
					System.out.print("💥");
				else if(docked)
					System.out.print("🔌");
				else
					System.out.print("✈️ ");
			}
			else if(env.getCell(i, j).isDanger()){
				System.out.print("🟥");
			}
			else if(visZones.contains(env.zoneOf(env.getCell(i, j)))){
				System.out.print("🟩");
			}
			else{
				int zoneRow = (currentZone - 1) / sideCount;
                int zoneCol = (currentZone - 1) % sideCount;

                if ((zoneRow + zoneCol) % 2 == 0) {
                    System.out.print("⬛");
                } else {
                    System.out.print("⬜");
                }
			}
		}
		System.out.print("\n");
	}
	// System.out.print("Visited Zones: ");
	// for(int i=0; i<visZones.size(); i++) {
	// 	System.out.print(visZones.get(i).toString() + " ");
	// }
	List<Integer> sortedZones = new LinkedList<>(visZones);
	sortedZones.sort(null);
	System.out.print("Zones visitées: ");
	for (Integer z : sortedZones) {
    	System.out.print(z + " ");
	}
}
}
