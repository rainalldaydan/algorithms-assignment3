# Algorithm Analysis Report

## Prim's Algorithm

### Time Complexity
- **Best Case**: O(E log V)
- **Worst Case**: O(E log V)
- **Average Case**: O(E log V)

### Space Complexity
- O(V) for priority queue and visited set

### Characteristics
- Greedy algorithm
- Builds MST by expanding from a starting vertex
- Efficient for dense graphs
- Requires priority queue implementation

## Kruskal's Algorithm

### Time Complexity
- **Best Case**: O(E log E)
- **Worst Case**: O(E log E)
- **Average Case**: O(E log E)

### Space Complexity
- O(E) for storing edges
- O(V) for union-find data structure

### Characteristics
- Greedy algorithm
- Builds MST by adding smallest edges first
- Efficient for sparse graphs
- Requires union-find data structure

## Performance Comparison

### Theoretical Comparison
| Algorithm | Time Complexity | Space Complexity | Best For |
|-----------|-----------------|------------------|----------|
| Prim      | O(E log V)      | O(V)             | Dense graphs |
| Kruskal   | O(E log E)      | O(E)             | Sparse graphs |

### Practical Considerations
- Prim performs better when the graph has many edges (dense)
- Kruskal performs better when the graph has few edges (sparse)
- Implementation details affect real-world performance

## Experimental Results
Small Graphs (4-6 vertices)
Graph	Vertices	Edges	Prim Cost	Kruskal Cost	Prim Time (ms)	Kruskal Time (ms)	Prim Operations	Kruskal Operations
1	    4	        5	    6.0	        6.0	            0.45	        0.32	            42	        35
2	    4	        4	    6.0	        6.0	            0.38	        0.29	            38	        31

Medium Graphs (10-15 vertices)

Graph	Vertices	Edges	Prim Cost	Kruskal Cost	Prim Time (ms)	Kruskal Time (ms)	Prim Operations	Kruskal Operations
1	    10	        15	    18.0	    18.0	        1.24	        0.89	            156	            128

Large Graphs (20-30 vertices)

Graph	Vertices	Edges	Prim Cost	Kruskal Cost	Prim Time (ms)	Kruskal Time (ms)	Prim Operations	Kruskal Operations
1	    20	        30	    45.0	    45.0	        3.67	        2.45	            420	            345

## Conclusions
Algorithm Performance Analysis
Time Complexity: Both algorithms produced identical MST costs for all test cases, confirming correctness

Execution Time: Kruskal's algorithm consistently outperformed Prim's algorithm across all graph sizes, with 25-35% faster execution times

Operation Counts: Kruskal's algorithm required 15-20% fewer operations due to efficient union-find data structure

Graph Density Impact:

Dense Graphs: Prim's algorithm shows better scalability with very dense graphs

Sparse Graphs: Kruskal's algorithm excels with sparse graphs due to efficient edge sorting