package mnam.interactions;

import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

import mnam.actions.*;
import mnam.data.Cell;
import mnam.data.Pair;
import mnam.drone.Drone;
import mnam.drone.Environnement;

public class ExhaustiveMain {

	public static void main(String[] args) {
		TerrainReader reader = new TerrainReader();
        String filename = "terrain.csv";
        reader.load(filename, null);
        Environnement env = new Environnement(reader.maxX, reader.maxY, reader.zoneCount);
        reader.load("terrain.csv", env);
        Drone drone = new Drone(env);
        
        List<Action> actions = new LinkedList<Action>();
		for(int x=0; x<=reader.maxX; x++) {
			for(int y=0; y<=reader.maxY; y++) {
				Cell c = env.getCell(x, y);
				actions.add(new MoveAction(c));
				actions.add(new AvoidAction(c));
			}
		}
		actions.add(new ChargeAction());
		actions.add(new DockAction());
		actions.add(new UndockAction());
		actions.add(new EmergencyStopAction());
		actions.add(new TakeOffAction());
		actions.add(new ReturnHomeAction());
		
		Map<Drone, List<Pair>> states = new HashMap<Drone, List<Pair>>();
		List<Drone> processing = new LinkedList<Drone>();
		states.put(drone, new LinkedList<Pair>());
		processing.add(drone);
		
		System.out.println("MODE EXHAUSTIF pour un terrain de dimension "+(drone.env.getMax().getX()+1)+"x"+(drone.env.getMax().getY()+1)+"("+drone.env.getZoneCount()+" zones)");
		System.out.println("Calcul en cours...");
		
		for(int k=0; k<processing.size(); k++) {
			//System.out.println("Processing:"+k);
			Drone currentDrone = processing.get(k);
			List<Action> possibleActions = new LinkedList<Action>();
			for(int i=0; i<actions.size(); i++) {
				Action a = actions.get(i);
				if(a.isPossible(currentDrone))
					possibleActions.add(a);
			}
			
			for (int i=0; i<possibleActions.size(); i++) {
				Action action = possibleActions.get(i);
				Drone duplicatedDrone = currentDrone.duplicate();
				action.execute(duplicatedDrone);
				states.get(currentDrone).add(new Pair(action, duplicatedDrone));
				if(!states.containsKey(duplicatedDrone)) {
					states.put(duplicatedDrone, new LinkedList<Pair>());
					processing.add(duplicatedDrone);
				}
			}
		}
		
		System.out.println(states.size()+" états");
		int cpt = 0;
		for (List<Pair> transitions : states.values()) {
		    cpt += transitions.size();
		}
		System.out.println(cpt+" transitions");
	}
}
