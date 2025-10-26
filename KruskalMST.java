import java.util.*;

public class KruskalMST {
    private List<Map<String, Object>> mstEdges;
    private double totalCost;
    private int operationsCount;

    public KruskalMST(List<String> vertices, List<Map<String, Object>> edges) {
        this.mstEdges = new ArrayList<>();
        this.totalCost = 0.0;
        this.operationsCount = 0;

        if (vertices.isEmpty()) return;

        List<Map<String, Object>> sortedEdges = new ArrayList<>(edges);
        sortedEdges.sort((a, b) -> Double.compare((Double)a.get("weight"), (Double)b.get("weight")));
        operationsCount += edges.size() * (int) Math.log(edges.size());

        UnionFind uf = new UnionFind(vertices);

        for (Map<String, Object> edge : sortedEdges) {
            operationsCount++;
            if (mstEdges.size() == vertices.size() - 1) break;

            String from = (String) edge.get("from");
            String to = (String) edge.get("to");
            double weight = (Double) edge.get("weight");

            if (!uf.connected(from, to)) {
                uf.union(from, to);
                mstEdges.add(edge);
                totalCost += weight;
                operationsCount += 3;
            }
        }

        if (mstEdges.size() != vertices.size() - 1 && !vertices.isEmpty()) {
            System.err.println("Warning: Graph may be disconnected. MST may not span all vertices.");
        }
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

    private static class UnionFind {
        private Map<String, String> parent;
        private Map<String, Integer> rank;

        public UnionFind(List<String> vertices) {
            parent = new HashMap<>();
            rank = new HashMap<>();
            for (String vertex : vertices) {
                parent.put(vertex, vertex);
                rank.put(vertex, 0);
            }
        }

        public String find(String x) {
            if (!parent.get(x).equals(x)) {
                parent.put(x, find(parent.get(x)));
            }
            return parent.get(x);
        }

        public boolean connected(String x, String y) {
            return find(x).equals(find(y));
        }

        public void union(String x, String y) {
            String rootX = find(x);
            String rootY = find(y);

            if (rootX.equals(rootY)) return;

            if (rank.get(rootX) < rank.get(rootY)) {
                parent.put(rootX, rootY);
            } else if (rank.get(rootX) > rank.get(rootY)) {
                parent.put(rootY, rootX);
            } else {
                parent.put(rootY, rootX);
                rank.put(rootX, rank.get(rootX) + 1);
            }
        }
    }
}