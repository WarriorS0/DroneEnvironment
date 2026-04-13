package mnam.actions;

import mnam.data.Cell;
import mnam.drone.Drone;

public class MoveAction implements Action {
	
	private Drone drone;
	private Cell start, end;
	
	public MoveAction(Drone drone, Cell start, Cell end) {
		this.drone = drone;
		this.start = start;
		this.end = end;
	}

	@Override
	public String getName() {
		return new String("move_step("+end.getX()+","+end.getY()+")");
	}

	@Override
	public boolean isPossible(Drone drone) {
		if(drone.docked() || !drone.airborne())
			return false;
		return true;
	}

	@Override
	public void execute(Drone drone) {
		// TODO Auto-generated method stub
		throw new RuntimeException("NYI");
	}

}
