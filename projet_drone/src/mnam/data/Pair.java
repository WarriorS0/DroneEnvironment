package mnam.data;

import mnam.actions.Action;
import mnam.drone.Drone;

public record Pair(Action action, Drone drone) {
	
	public boolean isNull() {
		return action==null && drone==null;
	}
}
