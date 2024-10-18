package MapData;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class BeamSearch {
    private static final Map<String, ArrayList<MapData.Destination>> adjList = new HashMap<>();
    private static final int BEAM_WIDTH = 2; 

    public static void main(String[] args) {
        try {
            initMapData();
        } catch (Exception e) {
            System.err.println("Error initializing map data: " + e.getMessage());
            return;
        }
        long startTime = System.nanoTime(); // Start time
        ArrayList<String> path = beamSearch("Aarau/Bahnhofstrasse/1", "Aarau/Bachstrasse/1");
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
        if (path == null) {
            System.out.println("No path found.");
            return;
        }
        System.out.print("Final solution: ");
        for (String node : path) System.out.printf("%s ", node);
        System.out.println();
    }

    private static ArrayList<String> beamSearch(String start, String end) {
        PriorityQueue<ArrayList<String>> paths = new PriorityQueue<>((a, b) -> a.size() - b.size());
        ArrayList<String> startingPath = new ArrayList<>();
        startingPath.add(start);
        paths.add(startingPath);

        while (!paths.isEmpty()) {
            PriorityQueue<ArrayList<String>> nextPaths = new PriorityQueue<>((a, b) -> a.size() - b.size());

            while (!paths.isEmpty()) {
                ArrayList<String> currentPath = paths.poll();
                String currentNode = currentPath.get(currentPath.size() - 1);

                if (currentNode.equals(end)) {
                    return currentPath;
                }

                ArrayList<MapData.Destination> neighbors = adjList.get(currentNode);
                if (neighbors != null) {
                    for (MapData.Destination neighbor : neighbors) {
                        String nextNode = neighbor.node();
                        if (!currentPath.contains(nextNode)) {
                            ArrayList<String> newPath = new ArrayList<>(currentPath);
                            newPath.add(nextNode);
                            nextPaths.add(newPath);
                        }
                    }
                }
            }

            int count = 0;
            while (!nextPaths.isEmpty() && count < BEAM_WIDTH) {
                paths.add(nextPaths.poll());
                count++;
            }
        }
        return null;
    }
}
