package mnam.interactions;

import mnam.actions.*;
import mnam.data.Cell;
import mnam.drone.Drone;
import mnam.drone.Environnement;
import java.util.List;
import java.util.Scanner;
import java.io.Reader;
import java.util.LinkedList;

public class InteractiveMain {
	
	public static void displayChoices(List<Action> actions) {
		System.out.println("Choices:");
		for(int i=0; i<actions.size(); i++) {
			System.out.println(i+": "+actions.get(i).getName());
		}
	}
	
	public static void main(String args[]) {
		
		int maxX = 5;
		int maxY = 5;
		int zoneCount = 4;
		
		Environnement env = new Environnement(maxX, maxY, zoneCount);
		Drone drone = new Drone(env);
		
		List<Action> actions = new LinkedList<Action>();
		for(int x=0; x<=maxX; x++) {
			for(int y=0; y<=maxY; y++) {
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
		
		while(true) {
			List<Action> possibleActions = new LinkedList<Action>();
			for(int i=0; i<actions.size(); i++) {
				Action a = actions.get(i);
				if(a.isPossible(drone))
					possibleActions.add(a);
			}
			Scanner s = new Scanner(System.in);
			drone.display();
			System.out.println("🔋Drone Battery: "+drone.battery().getLevel()+"%");
			displayChoices(possibleActions);
			int choice = s.nextInt();
			possibleActions.get(choice).execute(drone);
			
			if(drone.crashed()) {
				drone.display();
				System.exit(0);
			}
		}
	}
}
