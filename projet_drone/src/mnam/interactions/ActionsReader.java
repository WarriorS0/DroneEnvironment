package mnam.interactions;
import java.io.*;
import java.util.LinkedList;
import java.util.List;
import mnam.drone.Environnement;
import mnam.actions.*;

public class ActionsReader{
    public List<Action> readActions(String path,Environnement env){
        List<Action> Action_list=new LinkedList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.startsWith("#") || line.trim().isEmpty()) continue;
                String[] tokens = line.split(",");
                String action_name = tokens[0].trim().toUpperCase();

                switch(action_name){
                    case("TAKEOFF"):
                        Action_list.add(new TakeOffAction());
                        break;
                    case("DOCK"):
                        Action_list.add(new DockAction());
                        break;
                    case("UNDOCK"):
                        Action_list.add(new UndockAction());
                        break;
                    case("CHARGE"):
                        Action_list.add(new ChargeAction());
                        break;
                    case("RETURN_HOME"):
                        Action_list.add(new ReturnHomeAction());
                        break;
                    case("EMERGENCY_STOP"):
                        Action_list.add(new EmergencyStopAction());
                        break;
                    case("MOVE"):
                        int x=Integer.parseInt(tokens[1].trim());
                        int y=Integer.parseInt(tokens[2].trim());
                        Action_list.add(new MoveAction(env.getCell(x, y)));
                        break;
                    case("AVOID_MANEUVER"):
                        int a=Integer.parseInt(tokens[1].trim());
                        int b=Integer.parseInt(tokens[2].trim());
                        Action_list.add(new MoveAction(env.getCell(a, b)));
                        break;
                    default:
                        System.out.println("Action inconnue dans le fichier : " + action_name);
                }
            }





        }catch (IOException e) {
            System.err.println("Erreur de lecture du fichier d'actions : " + e.getMessage());
    }
    return Action_list;
}
}