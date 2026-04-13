package mnam.actions;

import mnam.drone.Drone;

public class EmergencyStopAction implements Action {
	
	@Override
	public String getName() {
		return new String("emergency_stop()");
	}

	@Override
	public boolean isPossible(Drone drone) {
		if(drone.crashed())
			return false;
		return true;
	}

	@Override
	public void execute(Drone drone) {
		drone.emergency_stop();
	}
}
