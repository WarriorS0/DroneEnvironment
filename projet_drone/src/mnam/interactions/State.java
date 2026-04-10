package mnam.interactions;

import mnam.drone.Drone;
import mnam.drone.Environnement;

public class State {
	
	Environnement env;
	Drone drone;
	
	public State(Environnement env, Drone drone) {
		this.env = env;
		this.drone = drone;
	}
}
