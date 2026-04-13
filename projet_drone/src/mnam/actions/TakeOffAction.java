package mnam.actions;

import mnam.drone.Drone;

public class TakeOffAction implements Action {

	@Override
	public String getName() {
		return new String("takeoff_cmd()");
	}

	@Override
	public boolean isPossible(Drone drone) {
		if(drone.docked() || drone.airborne() || drone.crashed() || drone.battery().getLevel() == 0)
			return false;
		return true;
	}

	@Override
	public void execute(Drone drone) {
		drone.takeoff_cmd();
	}
}
