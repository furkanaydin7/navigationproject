package MapData;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;

public class MapData {
    public record GPS(Integer east, Integer north) {}//Store GPS coordinates from edges. Source: Lecture "Search algorithms" from Prof. Dr. Bradley Richards (04-10-2024)
    public record Destination(String node, Double distance) {}//Store distance from edges. Source: Lecture "Search algorithms" from Prof. Dr. Bradley Richards (04-10-2024)

    //current use of Lausanne Data
    private static final String nodeFile = "src/main/java/MapData/mapData_Lausanne/Nodes.csv";
    private static final String edgeFile = "src/main/java/MapData/mapData_Lausanne/Edges.csv";
    static final HashMap<String, ArrayList<Destination>> adjList = new HashMap<>();//Source: Lecture "Search algorithms" from Prof. Dr. Bradley Richards (04-10-2024)
    static final HashMap<String, GPS> nodeList = new HashMap<>();//Source: Lecture "Search algorithms" from Prof. Dr. Bradley Richards (04-10-2024)

    //MapData Constructor
    public MapData() throws Exception {
        createNodeList();
        createAdjList();
    }

    public Map<String, GPS> getNodes() {
        return nodeList;
    }

    public Map<String, ArrayList<Destination>> getAdjacencyList() {
        return adjList;
    }

    //Method to create adjacency list
    private void createAdjList() throws Exception {
        File file = new File(edgeFile);
        try (Stream<String> lines = Files.lines(Paths.get(file.toURI()))) {
            lines.map(line -> line.split(";"))
                    .filter(a -> a.length >= 3)
                    .forEach(a -> {
                        String startNode = a[0];
                        String endNode = a[1];
                        Double distance = Double.parseDouble(a[2].trim());

                        adjList.computeIfAbsent(startNode, k -> new ArrayList<>())
                                .add(new Destination(endNode, distance));
                    });
        } catch (Exception e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
    }

    //Method to create node list
    private void createNodeList() throws Exception {
        File file = new File(nodeFile);
        try (Stream<String> lines = Files.lines(Paths.get(file.toURI()))) {
            lines.map(line -> line.split(";"))
                    .forEach(a -> nodeList.put(a[0], new GPS(Integer.parseInt(a[1].trim()), Integer.parseInt(a[2].trim()))));
        } catch (Exception e) {
            System.out.println( e.getMessage());
            e.printStackTrace();
        }
    }
}
