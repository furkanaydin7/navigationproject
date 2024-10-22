package MapData;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Map;

/**
 * Teile dieses Codes wurden aus dem Kurs-Repository "https://gitlab.fhnw.ch/bradley.richards/wi_softwareengineering_2023" verwendet.
 */
public class beam {

    /**
     * Wir verwenden eine innere Klasse "Path", da unsere Pfade nicht nur eine Liste besuchter Knoten enthalten,
     * sondern auch einen heuristischen Wert: Wie nah ist der letzte Knoten am endgültigen Ziel?
     */
    private record Path(ArrayList<String> nodes, long distanceToGoal) {};

    private static Map<String, ArrayList<MapData.Destination>> adjList;
    private static Map<String, MapData.GPS> nodeList;
    private static final int BEAM_WIDTH = 3; // Begrenzung der Anzahl der verfolgten Pfade

    public static void main(String[] args) {
        MapData data = null;
        try {
            data = new MapData();
        } catch (Exception e) {
            System.out.println("Error reading map data");
        }
        adjList = data.getAdjacencyList();
        nodeList = data.getNodes();

        long startTime = System.nanoTime(); // Start Zeit
        Path path = beamSearch("Suhr6", "Aarau/Herzogstrasse/1");//Pfad: Start - Ziel (manuell zu ändern)
        long endTime = System.nanoTime(); // End Zeit

        // Berechnung der Runtime
        long duration = (endTime - startTime);
        System.out.println("Dauer: " + duration + " Nanosekunden");
        if (path != null) {
            printPath(path.nodes);
        } else {
            System.out.println("Kein Pfad gefunden");
        }
    }

    /**
     * Methode zum Ausgeben des Pfades
     */
    private static void printPath(ArrayList<String> path) {
        System.out.print("Final solution: ");
        for (String node : path) System.out.printf("%s ", node);
        System.out.println();
    }

    /**
     * Methode zur Implementierung des Beam Search-Algorithmus.
     * @param start - Der Startknoten.
     * @param end - Der Zielknoten.
     * @return Der Pfad vom Start zum Ziel als Objekt der Klasse Path
     */
    private static Path beamSearch(String start, String end) {
        ArrayList<Path> paths = new ArrayList<>();
        paths.add(new Path(new ArrayList<>(Collections.singletonList(start)), distanceBetween(start, end)));

        while (!paths.isEmpty()) {
            // Sortiere die Pfade basierend auf der Distanz zum Ziel
            paths.sort(Comparator.comparingLong(Path::distanceToGoal));

            // Begrenze die Anzahl der verfolgten Pfade auf die Beam Width
            if (paths.size() > BEAM_WIDTH) {
                paths = new ArrayList<>(paths.subList(0, BEAM_WIDTH));
            }

            ArrayList<Path> newPaths = new ArrayList<>();
            for (Path path : paths) {
                String lastNode = path.nodes.get(path.nodes.size() - 1);
                if (lastNode.equals(end)) {
                    return path; // Ziel gefunden
                }
                ArrayList<MapData.Destination> connectedNodes = adjList.get(lastNode);
                if (connectedNodes != null) {
                    for (MapData.Destination d : connectedNodes) {
                        if (!path.nodes.contains(d.node())) {
                            ArrayList<String> newNodes = new ArrayList<>(path.nodes);
                            newNodes.add(d.node());
                            newPaths.add(new Path(newNodes, distanceBetween(d.node(), end)));
                        }
                    }
                }
            }
            paths = newPaths;
        }
        return null; // Kein Pfad gefunden
    }

    /**
     * Methode zur Berechnung der heuristischen Distanz zwischen einem gegebenen Knoten und dem Zielknoten.
     * @param node - Der Startknoten.
     * @param goal - Der Zielknoten.
     * @return Die heuristische Distanz zwischen dem Knoten und dem Ziel.
     */
    private static long distanceBetween(String node, String goal) {
        MapData.GPS lastPos = nodeList.get(node);
        MapData.GPS goalPos = nodeList.get(goal);
        long xDiff = lastPos.east() - goalPos.east();
        long yDiff = lastPos.north() - goalPos.north();
        return xDiff * xDiff + yDiff * yDiff;
    }
}
