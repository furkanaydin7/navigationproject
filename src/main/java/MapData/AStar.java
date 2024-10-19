package MapData;

import java.util.*;

/**
 * Teile dieses Codes wurden aus dem Kurs-Repository "https://gitlab.fhnw.ch/bradley.richards/wi_softwareengineering_2023" von Bradley Richards verwendet.
 * Kommentare wurden teilweise übernommen und in Deutsch übersetzt.
 */

public class AStar {

    /**
     * Wir verwenden eine innere Klasse "Path", da unsere Pfade nicht nur eine Liste besuchter Knoten enthalten,
     * sondern auch einen heuristischen Wert: Wie nah ist der letzte Knoten am endgültigen Ziel?
     */
    private record Path(ArrayList<String> nodes, double distanceSoFar, double distanceToGoal) {};

    //Listen für Knoten und Verbindungen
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
        List<String> path = aStar("Lausanne1z", "Basel/Falknerstrasse/1");//Pfad: Start - Ziel (manuell zu ändern)
        long endTime = System.nanoTime(); // End Zeit

        //Berechnung der Runtime
        long duration = (endTime - startTime);
        System.out.println("Dauer: " + duration + " Nanosekunden");
        printPath(path);
    }

    //Methode zum Ausgeben des Pfades
    private static void printPath(List<String> path) {
        System.out.print("Final solution: ");
        for (String node : path) System.out.printf("%s ", node);
        System.out.println();
    }

    /**
     * Klasse, die den Zustand eines Knotens während der Suche darstellt.
     * Sie speichert die bisher vom Startknoten zurückgelegte Distanz, die heuristische Distanz zum Ziel
     * und den vorherigen Knoten auf dem Pfad, der zu diesem aktuellen Knoten führt.
     * Dies hilft, den optimalen Pfad am Ende zu rekonstruieren.
     */
    private static class NodeInfo {
        double distanceSoFar;
        double distanceToGoal;
        String previousNode;

        public NodeInfo(double distanceSoFar, double distanceToGoal, String previousNode) {
            this.distanceSoFar = distanceSoFar;
            this.distanceToGoal = distanceToGoal;
            this.previousNode = previousNode;
        }
    }

    private static Map<String, NodeInfo> searchInfo = new HashMap<>();

    private static ArrayList<String> queue = new ArrayList<>();

    /**
     * Methode zur Implementierung des Algorithmus
     * @param start - Der Startknoten
     * @param end - Der Zielknoten
     * @return Liste der Knoten, die den optimalen Pfad vom Start zum Ziel darstellen
     */
    private static List<String> aStar(String start, String end) {
        searchInfo.put(start, new NodeInfo(0, distanceBetween(start, end), null));
        queue.add(start);

        String currentNode = findNodeLowestCost();
        while (currentNode != null && !currentNode.equals(end)) {
            ArrayList<MapData.Destination> connectedNodes = adjList.get(currentNode);
            for (MapData.Destination d : connectedNodes) {
                double distance = d.distance() + searchInfo.get(currentNode).distanceSoFar;
                if (searchInfo.containsKey(d.node())) {
                    NodeInfo nodeInfo = searchInfo.get(d.node());
                    if (distance < nodeInfo.distanceSoFar) {
                        nodeInfo.distanceSoFar = distance;
                        nodeInfo.previousNode = currentNode;
                        queue.add(d.node());
                    }
                } else {
                    NodeInfo nodeInfo = new NodeInfo(distance, distanceBetween(d.node(), end), currentNode);
                    searchInfo.put(d.node(), nodeInfo);
                    queue.add(d.node());
                }
            }
            currentNode = findNodeLowestCost();
        }

        if (currentNode == null) {
            return null; //keine Lösung gefunden
        } else {
            return reconstructPath(start, end);
        }
    }

    /**
     * Methode, um den nächsten Knoten zu finden, der erweitert werden soll, basierend auf den niedrigsten geschätzten Kosten (bisherige Distanz + Heuristik).
     * @return Der Name des Knotens mit den niedrigsten Kosten.
     */
    private static String findNodeLowestCost() {
        double shortestDistance = Double.MAX_VALUE;
        String result = null;
        for (String node : queue) {
            NodeInfo nodeInfo = searchInfo.get(node);
            if ( (nodeInfo.distanceSoFar + nodeInfo.distanceToGoal) < shortestDistance) {
                result = node;
                shortestDistance = nodeInfo.distanceSoFar + nodeInfo.distanceToGoal;
            }
        }
        if (result != null) queue.remove(result);
        return result;
    }

    /**
     * Rekonstruiere den optimalen Pfad vom Startknoten zum Zielknoten
     * @param start - Der Startknoten
     * @param end - Der Zielknoten
     * @return Eine Liste von Knoten, die den Pfad vom Start zum Ziel darstellen
     */
    private static List<String> reconstructPath(String start, String end) {
        ArrayList<String> nodeList = new ArrayList<>();
        nodeList.add(end);
        String currentNode = end;
        while (currentNode != start) {
            NodeInfo nodeInfo = searchInfo.get(currentNode);
            currentNode = nodeInfo.previousNode;
            nodeList.add(currentNode);
        }
        Collections.reverse(nodeList);
        return nodeList;
    }

    /**
     * Methode zur Berechnung der heuristischen Distanz zwischen einem gegebenen Knoten und dem Zielknoten
     * @param node - Der Startknoten
     * @param goal - Der Zielknoten
     * @return Die heuristische Distanz zwischen dem Knoten und dem Ziel
     */
    private static double distanceBetween(String node, String goal) {
        MapData.GPS lastPos = nodeList.get(node);
        MapData.GPS goalPos = nodeList.get(goal);
        long xDiff = lastPos.east() - goalPos.east();
        long yDiff = lastPos.north() - goalPos.north();
        return Math.sqrt(xDiff * xDiff + yDiff * yDiff);
    }
}
