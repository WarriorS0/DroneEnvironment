package mnam.actions;

import mnam.drone.Drone;

public class UndockAction implements Action {

	@Override
	public String getName() {
		return new String("undock");
	}

	@Override
	public boolean isPossible(Drone drone) {
		if((drone.getPos()).equals(drone.getBase())&&(drone.docked())&&!drone.crashed()&&drone.battery().getLevel()>0){
			return true;
		}
		return false;
	}

	@Override
	public void execute(Drone drone) {
		if(isPossible(drone)){
			drone.undock_cmd();
		}
	}
}
