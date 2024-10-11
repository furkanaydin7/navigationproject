package MapData;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class uses Lausanne map data
 *
 * Aktuell überschreibt diese Testklasse die Werte der Lausanne Map Data
 * Muss noch angepasst werden
 */

class MapDataTest {
    private MapData mapData;

    @BeforeEach
    public void setup() throws Exception {
        createTestNodeFile();
        createTestEdgeFile();

        mapData = new MapData();
    }

    @Test
    public void testCreateNodeList() {
        // Check nodes
        assertEquals(3, MapData.nodeList.size(), "There should be 3 nodes");
        assertTrue(MapData.nodeList.containsKey("A"), "Node A should exist");
        assertTrue(MapData.nodeList.containsKey("B"), "Node B should exist");
        assertTrue(MapData.nodeList.containsKey("C"), "Node C should exist");

        // Check coordinates
        MapData.GPS gpsA = MapData.nodeList.get("A");
        assertEquals(2537889, gpsA.east(), "Node A should have East coordinate 2537889");
        assertEquals(1151463, gpsA.north(), "Node A should have North coordinate 1151463");
    }

    @Test
    public void testCreateAdjList() {
        // Check edges
        assertEquals(2, MapData.adjList.size(), "There should be 2 nodes with edges");
        assertTrue(MapData.adjList.containsKey("A"), "Node A should exist in the adjList");
        assertTrue(MapData.adjList.containsKey("B"), "Node B should exist in the adjList");

        // Check distances
        ArrayList<MapData.Destination> destinationsA = MapData.adjList.get("A");
        assertEquals(2, destinationsA.size(), "Node A should have two destinations");
        assertEquals("B", destinationsA.get(0).node(), "First destination from A should be B");
        assertEquals(70.5, destinationsA.get(0).distance(), 0.01, "Distance from A to B should be 70.5");
        assertEquals("C", destinationsA.get(1).node(), "Second destination from A should be C");
        assertEquals(30.0, destinationsA.get(1).distance(), 0.01, "Distance from A to C should be 30.0");
    }

    // Helper methods to create temporary test files
    private void createTestNodeFile() throws IOException {
        try (FileWriter writer = new FileWriter("src/main/java/MapData/mapData_Lausanne/Nodes.csv")) {
            writer.write("A;2537889;1151463\n");
            writer.write("B;2637889;1251463\n");
            writer.write("C;2737889;1351463\n");
        }
    }

    private void createTestEdgeFile() throws IOException {
        try (FileWriter writer = new FileWriter("src/main/java/MapData/mapData_Lausanne/Edges.csv")) {
            writer.write("A;B;70.5\n");
            writer.write("A;C;30.0\n");
            writer.write("B;C;55.2\n");
        }
    }
}