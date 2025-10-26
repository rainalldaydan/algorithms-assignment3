import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

public class MSTTest {

    @Test
    public void testSmallGraphCorrectness() {
        List<String> vertices = Arrays.asList("A", "B", "C", "D");
        List<Map<String, Object>> edges = new ArrayList<>();
        edges.add(createEdge("A", "B", 1));
        edges.add(createEdge("A", "C", 4));
        edges.add(createEdge("B", "C", 2));
        edges.add(createEdge("C", "D", 3));
        edges.add(createEdge("B", "D", 5));

        PrimMST prim = new PrimMST(vertices, edges);
        KruskalMST kruskal = new KruskalMST(vertices, edges);

        assertEquals(prim.getTotalCost(), kruskal.getTotalCost(), 0.001);
        assertEquals(6.0, prim.getTotalCost(), 0.001);

        assertEquals(vertices.size() - 1, prim.getMstEdges().size());
        assertEquals(vertices.size() - 1, kruskal.getMstEdges().size());
    }

    @Test
    public void testMSTProperties() {
        List<String> vertices = Arrays.asList("A", "B", "C", "D", "E");
        List<Map<String, Object>> edges = new ArrayList<>();
        edges.add(createEdge("A", "B", 4));
        edges.add(createEdge("A", "C", 3));
        edges.add(createEdge("B", "C", 2));
        edges.add(createEdge("B", "D", 5));
        edges.add(createEdge("C", "D", 7));
        edges.add(createEdge("C", "E", 8));
        edges.add(createEdge("D", "E", 6));

        PrimMST prim = new PrimMST(vertices, edges);
        KruskalMST kruskal = new KruskalMST(vertices, edges);

        assertEquals(prim.getTotalCost(), kruskal.getTotalCost(), 0.001);

        Set<String> connectedVertices = new HashSet<>();
        for (Map<String, Object> edge : prim.getMstEdges()) {
            connectedVertices.add((String) edge.get("from"));
            connectedVertices.add((String) edge.get("to"));
        }
        assertEquals(vertices.size(), connectedVertices.size());
    }

    @Test
    public void testSingleVertexGraph() {
        List<String> vertices = Arrays.asList("A");
        List<Map<String, Object>> edges = new ArrayList<>();

        PrimMST prim = new PrimMST(vertices, edges);
        KruskalMST kruskal = new KruskalMST(vertices, edges);

        assertEquals(0, prim.getMstEdges().size());
        assertEquals(0, prim.getTotalCost(), 0.001);
        assertEquals(0, kruskal.getMstEdges().size());
        assertEquals(0, kruskal.getTotalCost(), 0.001);
    }

    @Test
    public void testTwoVertexGraph() {
        List<String> vertices = Arrays.asList("A", "B");
        List<Map<String, Object>> edges = new ArrayList<>();
        edges.add(createEdge("A", "B", 5));

        PrimMST prim = new PrimMST(vertices, edges);
        KruskalMST kruskal = new KruskalMST(vertices, edges);

        assertEquals(1, prim.getMstEdges().size());
        assertEquals(1, kruskal.getMstEdges().size());
        assertEquals(5.0, prim.getTotalCost(), 0.001);
        assertEquals(5.0, kruskal.getTotalCost(), 0.001);
        assertEquals(prim.getTotalCost(), kruskal.getTotalCost(), 0.001);
    }

    @Test
    public void testGraphWithMultipleEqualWeights() {
        List<String> vertices = Arrays.asList("A", "B", "C", "D");
        List<Map<String, Object>> edges = new ArrayList<>();
        edges.add(createEdge("A", "B", 1));
        edges.add(createEdge("B", "C", 1));
        edges.add(createEdge("C", "D", 1));
        edges.add(createEdge("A", "D", 2));

        PrimMST prim = new PrimMST(vertices, edges);
        KruskalMST kruskal = new KruskalMST(vertices, edges);

        assertEquals(3.0, prim.getTotalCost(), 0.001);
        assertEquals(3.0, kruskal.getTotalCost(), 0.001);
        assertEquals(prim.getTotalCost(), kruskal.getTotalCost(), 0.001);
    }

    private Map<String, Object> createEdge(String from, String to, double weight) {
        Map<String, Object> edge = new HashMap<>();
        edge.put("from", from);
        edge.put("to", to);
        edge.put("weight", weight);
        return edge;
    }
}