package mnam.interactions;

import mnam.actions.*;
import mnam.data.Cell;
import mnam.drone.Drone;
import mnam.drone.Environnement;
import java.util.List;
import java.util.Scanner;
import java.util.LinkedList;

public class AutoMain {
    public static void displayDroneFields(Drone drone) {
		System.out.println("-- INFO DRONE --");
		System.out.print("DOCKED : ");
		if(drone.docked())
			System.out.print("✅\n");
		else
			System.out.print("❌\n");
		
		System.out.print("AIRBORNE : ");
		if(drone.airborne())
			System.out.print("✅\n");
		else
			System.out.print("❌\n");
		
		System.out.print("CRASHED : ");
		if(drone.crashed())
			System.out.print("✅\n");
		else
			System.out.print("❌\n");
		System.out.println("🔋Drone Battery: "+drone.battery().getLevel()+"%");
        System.out.println("Probabilité de crash : "+drone.proba_crash+"%");
	}

    public static void ralentir(int millisecondes) {
    try {
        Thread.sleep(millisecondes);
    } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
    }
}
    public static void main(String args[]){
        TerrainReader reader = new TerrainReader();
        String filename = "terrain.csv";
        reader.load(filename, null);
        Environnement env = new Environnement(reader.maxX, reader.maxY, reader.zoneCount);
        reader.load("terrain.csv", env);
        Drone drone = new Drone(env);
        drone.proba_crash = reader.proba_crash;


        ActionsReader actionReader = new ActionsReader();
        List<Action> actions = actionReader.readActions("actions.csv", env);
        for (Action action : actions){
            
            if(action.isPossible(drone)){
                System.out.println("Exécution de :" + action.getName());
                action.execute(drone);
                drone.display();
                displayDroneFields(drone);
                ralentir(100);

                if(drone.crashed()){
                    System.out.println("Fin du programme, drone détruit.");
                    break;
                }
            }else{
                System.out.println("Action impossible : " + action.getName());
            }
        }

    }
}
