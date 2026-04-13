package mnam.actions;

import mnam.data.Cell;
import mnam.drone.Drone;
import mnam.drone.Environnement;

public class MoveAction implements Action {
	
	private Cell dest;
	
	public MoveAction(Cell dest) {
		this.dest = dest;
	}

	@Override
	public String getName() {
		return new String("move_step("+dest.getX()+","+dest.getY()+")");
	}

	@Override
	public boolean isPossible(Drone drone) {
		Environnement env = drone.env;
		if(
				drone.docked() || 
				!drone.airborne() || 
				!env.accessible(drone.getPos()).contains(dest) || 
				drone.battery().getLevel() == 0)
			return false;
		return true;
	}

	@Override
	public void execute(Drone drone) {
		drone.move_step(dest);
	}

}
