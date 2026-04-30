package mnam.interactions;

import mnam.actions.*;
import mnam.data.Cell;
import mnam.drone.Drone;
import mnam.drone.Environnement;
import java.util.List;
import java.util.Scanner;
import java.util.LinkedList;

public class InteractiveMain_v2 {

    public static void displayChoices(List<Action> actions) {
		System.out.println("Choices:");
		for(int i=0; i<actions.size(); i++) {
			System.out.println(i+": "+actions.get(i).getName());
		}
	}
	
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
    public static void main(String args[]) {
        // 1. Créer l'instance du lecteur
        TerrainReader reader = new TerrainReader();
        String filename = "terrain.csv";
        
        // 2. Première lecture : on récupère juste maxX, maxY et zoneCount
        // On passe 'null' car l'environnement n'est pas encore créé
        reader.load(filename, null);

        // 3. Initialisation de l'environnement avec les dimensions du fichier
        Environnement env = new Environnement(reader.maxX, reader.maxY, reader.zoneCount);
        
        // 4. Seconde lecture : on remplit l'environnement (Base et Dangers)
        reader.load("terrain.csv", env);

        // 5. Création du drone (il se placera automatiquement sur la base via le constructeur)
        Drone drone = new Drone(env);
        drone.proba_crash = reader.proba_crash;
        
        // ... reste de votre code (boucle d'actions) ...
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
		
		while(true) {
			List<Action> possibleActions = new LinkedList<Action>();
			for(int i=0; i<actions.size(); i++) {
				Action a = actions.get(i);
				if(a.isPossible(drone))
					possibleActions.add(a);
			}
			Scanner s = new Scanner(System.in);
			drone.display();
			System.out.println("");
			displayDroneFields(drone);
			System.out.println("");
			displayChoices(possibleActions);
			System.out.print("\nChoose a number: ");
			int choice = s.nextInt();
			
			if(choice < possibleActions.size()) {
				possibleActions.get(choice).execute(drone);
				
				if(drone.crashed()) {
					drone.display();
					System.out.println("");
					displayDroneFields(drone);
					System.exit(0);
				}
			}
		}
    }
}