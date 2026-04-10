package mnam.actions;

import mnam.drone.Drone;

public interface Action {
	String getName();
	boolean isPossible(Drone drone);
	void execute(Drone drone);
}
