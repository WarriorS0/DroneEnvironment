package mnam.interactions;

import java.io.*;
import mnam.drone.Environnement;

public class TerrainReader {
    public int maxX, maxY, zoneCount;
    int proba_crash = 100;
    public void load(String path, Environnement env) {
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.startsWith("#") || line.trim().isEmpty()) continue;
                String[] tokens = line.split(",");
                if(tokens.length == 0) continue; 
                String type = tokens[0].trim().toUpperCase();

                switch (type) {
                    case "PARAM":
                        if (tokens[1].equals("maxX")) maxX = Integer.parseInt(tokens[2]);
                        if (tokens[1].equals("maxY")) maxY = Integer.parseInt(tokens[2]);
                        if (tokens[1].equals("zoneCount")) zoneCount = Integer.parseInt(tokens[2]);
                        if (tokens[1].equals("proba_crash")) proba_crash = Math.max(0, Math.min(100, Integer.parseInt(tokens[2])));
                        break;
                    case "BASE":
                        if (env != null) env.setBaseCoords(Integer.parseInt(tokens[1]), Integer.parseInt(tokens[2]));
                        break;
                    case "DANGER":
                        if (env != null) env.setDanger(Integer.parseInt(tokens[1]), Integer.parseInt(tokens[2]));
                        break;
                    case "ZONE_DANGER":
                        if(env!=null) env.setZoneDanger(Integer.parseInt(tokens[1]),Integer.parseInt(tokens[2]),Integer.parseInt(tokens[3]),Integer.parseInt(tokens[4]));
                        break;
                    case "LIGNE_DANGER":
                        if(env!=null) env.setZoneDanger(Integer.parseInt(tokens[1]),Integer.parseInt(tokens[2]),Integer.parseInt(tokens[1]),Integer.parseInt(tokens[3]));
                        break;
                    case "COLONNE_DANGER":
                        if(env!=null) env.setZoneDanger(Integer.parseInt(tokens[2]),Integer.parseInt(tokens[1]),Integer.parseInt(tokens[3]),Integer.parseInt(tokens[1]));
                        break;
                    case "DIAGONALE_DANGER":
                        if(env!=null) env.setDiagonaleDanger(Integer.parseInt(tokens[1]),Integer.parseInt(tokens[2]),Integer.parseInt(tokens[3]),Integer.parseInt(tokens[4]));

                }
            }
        } catch (IOException e) {
            File f = new File(path);
            System.err.println("Fichier non trouvé ! Java a cherché ici : " + f.getAbsolutePath());
        }
    }
}