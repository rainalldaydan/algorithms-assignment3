import java.util.*;

public class PrimMST {
    private List<Map<String, Object>> mstEdges;
    private double totalCost;
    private int operationsCount;

    public PrimMST(List<String> vertices, List<Map<String, Object>> edges) {
        this.mstEdges = new ArrayList<>();
        this.totalCost = 0.0;
        this.operationsCount = 0;

        if (vertices.isEmpty()) return;

        Set<String> visited = new HashSet<>();
        PriorityQueue<Map<String, Object>> pq = new PriorityQueue<>(
                (a, b) -> Double.compare((Double)a.get("weight"), (Double)b.get("weight"))
        );

        String start = vertices.get(0);
        visited.add(start);
        operationsCount++;

        for (Map<String, Object> edge : edges) {
            String from = (String) edge.get("from");
            String to = (String) edge.get("to");
            double weight = (Double) edge.get("weight");

            if (from.equals(start) || to.equals(start)) {
                pq.offer(createEdgeMap(from, to, weight));
                operationsCount++;
            }
        }

        while (!pq.isEmpty() && visited.size() < vertices.size()) {
            Map<String, Object> edge = pq.poll();
            operationsCount++;

            String from = (String) edge.get("from");
            String to = (String) edge.get("to");
            double weight = (Double) edge.get("weight");

            String unvisitedVertex = null;
            if (visited.contains(from) && !visited.contains(to)) {
                unvisitedVertex = to;
            } else if (visited.contains(to) && !visited.contains(from)) {
                unvisitedVertex = from;
            }

            if (unvisitedVertex != null) {
                visited.add(unvisitedVertex);
                mstEdges.add(edge);
                totalCost += weight;
                operationsCount += 3;

                for (Map<String, Object> e : edges) {
                    String f = (String) e.get("from");
                    String t = (String) e.get("to");
                    double w = (Double) e.get("weight");

                    if ((f.equals(unvisitedVertex) && !visited.contains(t)) ||
                            (t.equals(unvisitedVertex) && !visited.contains(f))) {
                        pq.offer(createEdgeMap(f, t, w));
                        operationsCount += 2;
                    }
                }
            }
        }

        if (visited.size() != vertices.size()) {
            System.err.println("Warning: Graph may be disconnected. MST may not span all vertices.");
        }
    }

    private Map<String, Object> createEdgeMap(String from, String to, double weight) {
        Map<String, Object> edge = new HashMap<>();
        edge.put("from", from);
        edge.put("to", to);
        edge.put("weight", weight);
        return edge;
    }

    public List<Map<String, Object>> getMstEdges() {
        return new ArrayList<>(mstEdges);
    }

    public double getTotalCost() {
        return totalCost;
    }

    public int getOperationsCount() {
        return operationsCount;
    }
}