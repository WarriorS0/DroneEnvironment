package mnam.actions;

import mnam.drone.Drone;

public class DockAction implements Action {

	@Override
	public String getName() {
		return new String("dock");
	}

	@Override
	public boolean isPossible(Drone drone) {
		if((drone.getPos()).equals(drone.getBase())&&(!drone.docked())&&!drone.crashed()&&drone.airborne()){
			return true;
		}
		return false;
	}

	@Override
	public void execute(Drone drone) {
		if(isPossible(drone)){
			drone.dock_cmd();
		}
	}
}
