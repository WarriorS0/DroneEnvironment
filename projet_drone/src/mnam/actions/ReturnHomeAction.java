package mnam.actions;

import mnam.drone.Drone;

public class ReturnHomeAction implements Action {

	@Override
	public String getName() {
		return new String("return_home()");
	}

	@Override
	public boolean isPossible(Drone drone) {
		if(drone.crashed() || !drone.airborne() || drone.docked() || drone.battery().getLevel() == 0)
			return false;
		return true;
	}

	@Override
	public void execute(Drone drone) {
		drone.return_home();
	}
}
