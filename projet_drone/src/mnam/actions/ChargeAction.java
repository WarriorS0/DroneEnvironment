package mnam.actions;

import mnam.drone.Drone;

public class ChargeAction implements Action {

	@Override
	public String getName() {
		return new String("charge_step()");
	}

	@Override
	public boolean isPossible(Drone drone) {
		if(!drone.docked() || drone.crashed())
			return false;
		return true;
	}

	@Override
	public void execute(Drone drone) {
		drone.charge_step();
	}
}
