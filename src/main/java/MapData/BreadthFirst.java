package MapData;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * Teile dieses Codes wurden aus dem Kurs-Repository "https://gitlab.fhnw.ch/bradley.richards/wi_softwareengineering_2023" verwendet.
 * Einige Code-Teile wurden von ChatGPT umgeschrieben, um die Edges und Nodes von unseren csv-Dateien zu holen.
 */
public class BreadthFirst {

    private static final Map<String, ArrayList<MapData.Destination>> adjList = new HashMap<>();

    public static void main(String[] args) {
        try {
            initMapData();
        } catch (Exception e) {
            System.err.println("Error initializing map data: " + e.getMessage());
            return;
        }

        long startTime = System.nanoTime(); // Start time
        ArrayList<String> path = breadthFirst("Lausanne1z", "Basel/Falknerstrasse/1");
        long endTime = System.nanoTime(); // End time

        long duration = (endTime - startTime);
        System.out.println("Dauer: " + duration + " Nanosekunden");
        printPath(path);
    }

    private static void initMapData() throws Exception {
        MapData mapData = new MapData();
        adjList.putAll(mapData.getAdjacencyList());
    }


    private static void printPath(ArrayList<String> path) {
        System.out.print("Final solution: ");
        for (String node : path) System.out.printf("%s ", node);
        System.out.println();
    }

    private static ArrayList<String> breadthFirst(String start, String end) {
        ArrayList<ArrayList<String>> paths = new ArrayList<>();
        ArrayList<String> startingPath = new ArrayList<>();
        startingPath.add(start);
        paths.add(startingPath); // Add starting node to path

        boolean solutionFound = false;
        while (!solutionFound && paths.size() > 0) {
            // Remove the first element from the paths
            ArrayList<String> oldPath = paths.remove(0);

            // Extend it in all possible ways, adding each new path to the end of the list
            String current = oldPath.get(oldPath.size() - 1);
            ArrayList<MapData.Destination> connectedNodes = adjList.get(current);
            if (connectedNodes != null) {
                for (MapData.Destination destination : connectedNodes) {
                    String nextNode = destination.node();
                    if (!oldPath.contains(nextNode)) {
                        ArrayList<String> newPath = new ArrayList<>(oldPath);
                        newPath.add(nextNode);
                        paths.add(newPath);
                        if (nextNode.equals(end)) {
                            solutionFound = true;
                            return newPath; // Return the found path
                        }
                    }
                }
            }
        }
        return null;
    }
}
