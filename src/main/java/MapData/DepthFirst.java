package MapData;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * Teile dieses Codes wurden aus dem Kurs-Repository "https://gitlab.fhnw.ch/bradley.richards/wi_softwareengineering_2023" verwendet.
 * Einige Code-Teile wurden von ChatGPT umgeschrieben, um die Edges und Nodes von unseren csv-Dateien zu holen.
 */
public class DepthFirst {

    private static final Map<String, ArrayList<MapData.Destination>> adjList = new HashMap<>();
    private static final Map<String, MapData.GPS> nodes = new HashMap<>();

    public static void main(String[] args) {
        try {
            initMapData();
        } catch (Exception e) {
            System.err.println("Error initializing map data: " + e.getMessage());
            return;
        }

        long startTime = System.nanoTime(); // Start time
        ArrayList<String> path = depthFirst("Suhr6", "Aarau/Herzogstrasse/1");
        long endTime = System.nanoTime(); // End time

        long duration = (endTime - startTime);
        System.out.println("Dauer: " + duration + " Nanosekunden");
        printPath(path);
    }

    private static void initMapData() throws Exception {
        MapData mapData = new MapData();
        adjList.putAll(mapData.getAdjacencyList());
        nodes.putAll(mapData.getNodes());
    }

    private static void printPath(ArrayList<String> path) {
        System.out.print("Final solution: ");
        for (String node : path) System.out.printf("%s ", node);
        System.out.println();
    }

    private static ArrayList<String> depthFirst(String start, String end) {
        ArrayList<String> path = new ArrayList<>();
        path.add(start); // Add starting node to path

        // Search using a recursive method
        return depthFirstRecursive(path, start, end);
    }

    private static ArrayList<String> depthFirstRecursive(ArrayList<String> path, String current, String end) {
        if (current.equals(end)) { // Base case - we are finished!
            // Nothing to do...
        } else { // Recursive case - add a node to the path
            ArrayList<MapData.Destination> connectedNodes = adjList.get(current);
            if (connectedNodes != null) {
                for (MapData.Destination destination : connectedNodes) {
                    String nextNode = destination.node();
                    if (!haveBeenThere(path, nextNode)) {
                        path.add(nextNode);
                        depthFirstRecursive(path, nextNode, end);
                        // If we have a solution, stop the loop!
                        if (path.get(path.size() - 1).equals(end)) break;

                        // If we are here, remove the last node from the path, so we can add a different one
                        path.remove(path.size() - 1);
                    }
                }
            }
        }
        return path;
    }

    private static boolean haveBeenThere(ArrayList<String> path, String where) {
        boolean found = false;
        for (String node : path) {
            found = found || node.equals(where);
        }
        return found;
    }
}
