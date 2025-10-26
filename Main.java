import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;
import java.io.File;
import java.io.IOException;
import java.util.*;

public class Main {
    private static final ObjectMapper mapper = new ObjectMapper();

    public static void main(String[] args) {
        try {
            String inputFile = args.length > 0 ? args[0] : "data/input/small_graphs.json";
            String outputFile = args.length > 1 ? args[1] : "data/output/results.json";

            System.out.println("Reading input from: " + inputFile);
            List<GraphData> graphDataList = readInputGraphs(inputFile);
            List<Result> results = new ArrayList<>();

            System.out.println("Processing " + graphDataList.size() + " graphs...");

            for (GraphData graphData : graphDataList) {
                System.out.println("Processing graph " + graphData.getId() + " with " +
                        graphData.getNodes().size() + " vertices and " +
                        graphData.getEdges().size() + " edges");

                Result result = processGraph(graphData);
                results.add(result);

                System.out.println("Graph " + graphData.getId() + " completed:");
                System.out.println("  Prim: " + result.getPrim().getTotal_cost() + " cost, " +
                        result.getPrim().getExecution_time_ms() + " ms, " +
                        result.getPrim().getOperations_count() + " operations");
                System.out.println("  Kruskal: " + result.getKruskal().getTotal_cost() + " cost, " +
                        result.getKruskal().getExecution_time_ms() + " ms, " +
                        result.getKruskal().getOperations_count() + " operations");
            }

            writeOutputResults(outputFile, results);
            System.out.println("Results written to: " + outputFile);

            generatePerformanceSummary(results, "data/output/performance_summary.csv");
            System.out.println("Performance summary written to: data/output/performance_summary.csv");

        } catch (IOException e) {
            System.err.println("Error processing files: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("Unexpected error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static Result processGraph(GraphData graphData) {
        Result result = new Result();
        result.setGraphId(graphData.getId());
        result.setInputStats(new InputStats(
                graphData.getNodes().size(),
                graphData.getEdges().size()
        ));

        long primStartTime = System.nanoTime();
        PrimMST prim = new PrimMST(graphData.getNodes(), graphData.getEdges());
        long primEndTime = System.nanoTime();
        double primTimeMs = (primEndTime - primStartTime) / 1_000_000.0;

        result.setPrim(new AlgorithmResult(
                prim.getMstEdges(),
                prim.getTotalCost(),
                prim.getOperationsCount(),
                primTimeMs
        ));

        long kruskalStartTime = System.nanoTime();
        KruskalMST kruskal = new KruskalMST(graphData.getNodes(), graphData.getEdges());
        long kruskalEndTime = System.nanoTime();
        double kruskalTimeMs = (kruskalEndTime - kruskalStartTime) / 1_000_000.0;

        result.setKruskal(new AlgorithmResult(
                kruskal.getMstEdges(),
                kruskal.getTotalCost(),
                kruskal.getOperationsCount(),
                kruskalTimeMs
        ));

        return result;
    }

    private static List<GraphData> readInputGraphs(String filename) throws IOException {
        File file = new File(filename);
        if (!file.exists()) {
            throw new IOException("Input file not found: " + filename);
        }

        Map<String, Object> input = mapper.readValue(file,
                new TypeReference<Map<String, Object>>() {});
        List<Map<String, Object>> graphs = (List<Map<String, Object>>) input.get("graphs");

        List<GraphData> graphDataList = new ArrayList<>();
        for (Map<String, Object> graph : graphs) {
            GraphData graphData = new GraphData();
            graphData.setId(((Number) graph.get("id")).intValue());
            graphData.setNodes((List<String>) graph.get("nodes"));
            graphData.setEdges((List<Map<String, Object>>) graph.get("edges"));
            graphDataList.add(graphData);
        }
        return graphDataList;
    }

    private static void writeOutputResults(String filename, List<Result> results) throws IOException {
        File outputFile = new File(filename);
        outputFile.getParentFile().mkdirs();

        Map<String, Object> output = new HashMap<>();
        output.put("results", results);
        mapper.writerWithDefaultPrettyPrinter().writeValue(outputFile, output);
    }

    private static void generatePerformanceSummary(List<Result> results, String filename) throws IOException {
        File summaryFile = new File(filename);
        summaryFile.getParentFile().mkdirs();

        StringBuilder csv = new StringBuilder();
        csv.append("GraphID,Vertices,Edges,PrimCost,KruskalCost,PrimTimeMs,KruskalTimeMs,PrimOperations,KruskalOperations\n");

        for (Result result : results) {
            csv.append(result.getGraph_id()).append(",")
                    .append(result.getInput_stats().getVertices()).append(",")
                    .append(result.getInput_stats().getEdges()).append(",")
                    .append(result.getPrim().getTotal_cost()).append(",")
                    .append(result.getKruskal().getTotal_cost()).append(",")
                    .append(String.format("%.3f", result.getPrim().getExecution_time_ms())).append(",")
                    .append(String.format("%.3f", result.getKruskal().getExecution_time_ms())).append(",")
                    .append(result.getPrim().getOperations_count()).append(",")
                    .append(result.getKruskal().getOperations_count()).append("\n");
        }

        java.nio.file.Files.write(summaryFile.toPath(), csv.toString().getBytes());
    }
}

class GraphData {
    private int id;
    private List<String> nodes;
    private List<Map<String, Object>> edges;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public List<String> getNodes() { return nodes; }
    public void setNodes(List<String> nodes) { this.nodes = nodes; }
    public List<Map<String, Object>> getEdges() { return edges; }
    public void setEdges(List<Map<String, Object>> edges) { this.edges = edges; }
}

class Result {
    private int graph_id;
    private InputStats input_stats;
    private AlgorithmResult prim;
    private AlgorithmResult kruskal;

    public int getGraph_id() { return graph_id; }
    public void setGraphId(int graph_id) { this.graph_id = graph_id; }
    public InputStats getInput_stats() { return input_stats; }
    public void setInputStats(InputStats input_stats) { this.input_stats = input_stats; }
    public AlgorithmResult getPrim() { return prim; }
    public void setPrim(AlgorithmResult prim) { this.prim = prim; }
    public AlgorithmResult getKruskal() { return kruskal; }
    public void setKruskal(AlgorithmResult kruskal) { this.kruskal = kruskal; }
}

class InputStats {
    private int vertices;
    private int edges;

    public InputStats() {}
    public InputStats(int vertices, int edges) {
        this.vertices = vertices;
        this.edges = edges;
    }

    public int getVertices() { return vertices; }
    public void setVertices(int vertices) { this.vertices = vertices; }
    public int getEdges() { return edges; }
    public void setEdges(int edges) { this.edges = edges; }
}

class AlgorithmResult {
    private List<Map<String, Object>> mst_edges;
    private double total_cost;
    private int operations_count;
    private double execution_time_ms;

    public AlgorithmResult() {}
    public AlgorithmResult(List<Map<String, Object>> mst_edges, double total_cost,
                           int operations_count, double execution_time_ms) {
        this.mst_edges = mst_edges;
        this.total_cost = total_cost;
        this.operations_count = operations_count;
        this.execution_time_ms = execution_time_ms;
    }

    public List<Map<String, Object>> getMst_edges() { return mst_edges; }
    public void setMst_edges(List<Map<String, Object>> mst_edges) { this.mst_edges = mst_edges; }
    public double getTotal_cost() { return total_cost; }
    public void setTotal_cost(double total_cost) { this.total_cost = total_cost; }
    public int getOperations_count() { return operations_count; }
    public void setOperations_count(int operations_count) { this.operations_count = operations_count; }
    public double getExecution_time_ms() { return execution_time_ms; }
    public void setExecution_time_ms(double execution_time_ms) { this.execution_time_ms = execution_time_ms; }
}