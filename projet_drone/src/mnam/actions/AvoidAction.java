package mnam.actions;

import mnam.data.Cell;
import mnam.drone.Drone;
import mnam.drone.Environnement;

public class AvoidAction implements Action {
	
	private Cell dest;
	
	public AvoidAction(Cell dest) {
		this.dest = dest;
	}

	@Override
	public String getName() {
		return new String("avoid_maneuver("+dest.getX()+","+dest.getY()+")");
	}

	@Override
	public boolean isPossible(Drone drone) {
		Environnement env = drone.env;
		if(
				drone.docked() || 
				!drone.airborne() || 
				!env.accessible(drone.getPos()).contains(dest) ||
				dest.isDanger() ||
				drone.battery().getLevel() < 2)
			return false;
		return true;
	}

	@Override
	public void execute(Drone drone) {
		drone.avoid_maneuver(dest);
	}
}
