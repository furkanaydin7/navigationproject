package MapData;

public class MapTest {
    public static void main(String[] args) {
        try {
            MapData mapData = new MapData();

            // Print node list
            System.out.println("Node List:");
            MapData.nodeList.forEach((node, gps) ->
                    System.out.println(node + ", " + gps.east() + ", " + gps.north()));

            // Print the adjList
            System.out.println("\nAdjacency List:");
            MapData.adjList.forEach((startNode, destinations) -> {
                destinations.forEach(dest ->
                        System.out.println(startNode + ", " + dest.node() + ", " + dest.distance()));
            });
        } catch (Exception e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
    }
}
