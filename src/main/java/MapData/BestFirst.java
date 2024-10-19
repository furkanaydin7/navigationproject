package MapData;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

/**
 * Teile dieses Codes wurden aus dem Kurs-Repository "https://gitlab.fhnw.ch/bradley.richards/wi_softwareengineering_2023" verwendet.
 * Kommentare wurden teilweise übernommen und in Deutsch übersetzt.
 */
public class BestFirst {

    /**
     * Wir verwenden eine innere Klasse "Path", da unsere Pfade nicht nur eine Liste besuchter Knoten enthalten,
     * sondern auch einen heuristischen Wert: Wie nah ist der letzte Knoten am endgültigen Ziel?
     */
    private record Path(ArrayList<String> nodes, long distanceToGoal) {};

    private static Map<String, ArrayList<MapData.Destination>> adjList;
    private static Map<String, MapData.GPS> nodeList;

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
        Path path = bestFirst("Lausanne1z", "Basel/Falknerstrasse/1");//Pfad: Start - Ziel (manuell zu ändern)
        long endTime = System.nanoTime(); // End Zeit

        //Berechnung der Runtime
        long duration = (endTime - startTime);
        System.out.println("Dauer: " + duration + " Nanosekunden");
        printPath(path.nodes);
    }

    //Methode zum Ausgeben des Pfades
    private static void printPath(ArrayList<String> path) {
        System.out.print("Final solution: ");
        for (String node : path) System.out.printf("%s ", node);
        System.out.println();
    }

    /**
     * Methode zur Implementierung des Best-First-Algorithmus
     * @param start - Der Startknoten
     * @param end - Der Zielknoten
     * @return Der Pfad vom Start zum Ziel als Objekt der Klasse Path
     */
    private static Path bestFirst(String start, String end) {
        ArrayList<Path> paths = new ArrayList<>();
        ArrayList<String> startingNodeList = new ArrayList<>(Arrays.asList(start));
        paths.add(new Path(startingNodeList, distanceBetween(start, end)));

        boolean solutionFound = false;
        while (!solutionFound && paths.size() > 0) {
            int bestIndex = bestPath(paths, end);
            Path oldPath = paths.remove(bestIndex);

            ArrayList<String> oldNodes = oldPath.nodes;
            String lastNode = oldNodes.get(oldNodes.size() - 1);
            ArrayList<MapData.Destination> connectedNodes = adjList.get(lastNode);
            for (MapData.Destination d : connectedNodes) {
                if (!oldNodes.contains(d.node())) {
                    ArrayList<String> newNodes = (ArrayList<String>) oldNodes.clone();
                    newNodes.add(d.node());
                    paths.add(new Path(newNodes, distanceBetween(d.node(), end)));
                    if (d.node().equals(end)) {
                        solutionFound = true;
                        break;
                    }
                }
            }
        }
        return paths.size() == 0 ? null : paths.get(paths.size() - 1);
    }

     /**
     * Methode zur Ermittlung des besten Pfades in der Liste, basierend auf der geringsten Distanz zum Ziel.
     * @param paths - Liste der aktuell bekannten Pfade.
     * @param goal - Der Zielknoten.
     * @return Der Index des Pfades mit der geringsten Distanz zum Ziel.
     */
    private static int bestPath(ArrayList<Path> paths, String goal) {
        int bestPath = 0;
        long smallestDistance = paths.get(0).distanceToGoal;
        for (int i = 1; i < paths.size(); i++) {
            if (paths.get(i).distanceToGoal < smallestDistance) {
                bestPath = i;
                smallestDistance = paths.get(i).distanceToGoal;
            }
        }
        return bestPath;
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
