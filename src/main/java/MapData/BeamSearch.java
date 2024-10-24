package MapData;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class BeamSearch {
    private static final Map<String, ArrayList<MapData.Destination>> adjList = new HashMap<>();
    //private static final int BEAM_WIDTH = 3;
    private static final long MAX_RUNTIME = 10000000000L; // 10 Sekunden

    public static void main(String[] args) {
        try {
            initMapData();
        } catch (Exception e) {
            System.err.println("Error initializing map data: " + e.getMessage());
            return;
        }
        long startTime = System.nanoTime(); // Start time
        //ArrayList<String> path = beamSearch("Suhr6", "Aarau/Herzogstrasse/1");
        ArrayList<String> path = null;
        int beamWidth = 2;
        while (System.nanoTime() - startTime < MAX_RUNTIME) {
            path = beamSearch("Lausanne1z", "Basel/Falknerstrasse/1", beamWidth);
            if (path != null) {
                break;
            }
            beamWidth++;
        }
        long endTime = System.nanoTime(); // End time

        long duration = (endTime - startTime);
        System.out.println("Dauer: " + duration + " Nanosekunden");
        System.out.println("Verwendete Beam Width: " + beamWidth);
        printPath(path);
    }

    private static void initMapData() throws Exception {
        MapData mapData = new MapData();
        adjList.putAll(mapData.getAdjacencyList());
    }

    private static void printPath(ArrayList<String> path) {
        if (path == null) {
            System.out.println("No path found.");
            return;
        }
        System.out.print("Final solution: ");
        for (String node : path) System.out.printf("%s ", node);
        System.out.println();
    }

    private static ArrayList<String> beamSearch(String start, String end, int beamWidth) {
        // PriorityQueue, um die Pfade basierend auf ihrer Länge zu sortieren
        PriorityQueue<ArrayList<String>> paths = new PriorityQueue<>((a, b) -> a.size() - b.size());
        ArrayList<String> startingPath = new ArrayList<>();
        startingPath.add(start);
        paths.add(startingPath);

        while (!paths.isEmpty()) {
            PriorityQueue<ArrayList<String>> nextPaths = new PriorityQueue<>((a, b) -> a.size() - b.size());

            // Alle aktuellen Pfade durchgehen
            while (!paths.isEmpty()) {
                ArrayList<String> currentPath = paths.poll(); // kürzesten Pfad nehmen
                String currentNode = currentPath.get(currentPath.size() - 1);

                if (currentNode.equals(end)) {
                    return currentPath;
                }

                // Nachbarn des aktuellen Knotens holen
                ArrayList<MapData.Destination> neighbors = adjList.get(currentNode);
                if (neighbors != null) {
                    for (MapData.Destination neighbor : neighbors) {
                        String nextNode = neighbor.node();
                        // Prüfen, ob der Nachbar bereits im Pfad enthalten ist
                        if (!currentPath.contains(nextNode)) {
                            // Neuen Pfad erstellen und zur Liste der nächsten Pfade hinzufügen
                            ArrayList<String> newPath = new ArrayList<>(currentPath);
                            newPath.add(nextNode);
                            nextPaths.add(newPath);
                        }
                    }
                }
            }

            // Die besten Pfade auswählen
            int count = 0;
            while (!nextPaths.isEmpty() && count < beamWidth) {
                paths.add(nextPaths.poll());
                count++;
            }
        }
        return null;
    }
}
