import java.util.*;

// =======================
// FACILITY (BST NODE)
// =======================
class Facility {
    int id;
    String name;
    Facility left, right;

    Facility(int id, String name) {
        this.id = id;
        this.name = name;
        left = right = null;
    }
}

// =======================
// BST FOR FACILITIES
// =======================
class FacilityBST {
    Facility root;

    Facility insert(Facility root, int id, String name) {
        if (root == null) return new Facility(id, name);

        if (id < root.id)
            root.left = insert(root.left, id, name);
        else
            root.right = insert(root.right, id, name);

        return root;
    }

    void inorder(Facility root) {
        if (root != null) {
            inorder(root.left);
            System.out.println(root.id + " - " + root.name);
            inorder(root.right);
        }
    }
}

// =======================
// GRAPH FOR CAMPUS
// =======================
class Graph {
    int V;
    List<List<Integer>> adj;

    Graph(int V) {
        this.V = V;
        adj = new ArrayList<>();
        for (int i = 0; i < V; i++)
            adj.add(new ArrayList<>());
    }

    void addEdge(int u, int v) {
        adj.get(u).add(v);
        adj.get(v).add(u);
    }

    // BFS - nearest facility
    void bfs(int start) {
        boolean[] visited = new boolean[V];
        Queue<Integer> q = new LinkedList<>();

        visited[start] = true;
        q.add(start);

        System.out.print("BFS Traversal: ");
        while (!q.isEmpty()) {
            int node = q.poll();
            System.out.print(node + " ");

            for (int n : adj.get(node)) {
                if (!visited[n]) {
                    visited[n] = true;
                    q.add(n);
                }
            }
        }
        System.out.println();
    }

    // FIX 1: dfs() moved INSIDE the Graph class (was floating outside before)
    void dfs(int node, boolean[] visited) {
        visited[node] = true;
        System.out.print(node + " ");

        for (int n : adj.get(node)) {
            if (!visited[n])
                dfs(n, visited);
        }
    }
}

// =======================
// DIJKSTRA (Shortest Path)
// =======================
class Dijkstra {
    static void shortestPath(int[][] graph, int src) {
        int n = graph.length;
        int[] dist = new int[n];
        boolean[] visited = new boolean[n];

        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        for (int i = 0; i < n - 1; i++) {
            int u = -1;

            for (int j = 0; j < n; j++) {
                if (!visited[j] && (u == -1 || dist[j] < dist[u]))
                    u = j;
            }

            visited[u] = true;

            for (int v = 0; v < n; v++) {
                // FIX 2: Guard against Integer.MAX_VALUE overflow in Dijkstra
                if (graph[u][v] != 0 && dist[u] != Integer.MAX_VALUE
                        && dist[u] + graph[u][v] < dist[v]) {
                    dist[v] = dist[u] + graph[u][v];
                }
            }
        }

        System.out.println("Shortest distances from node " + src);
        for (int i = 0; i < n; i++)
            System.out.println("To " + i + " = " + dist[i]);
    }
}

// =======================
// MERGE SORT (Bookings)
// =======================
class BookingSorter {
    static void mergeSort(int[] arr, int l, int r) {
        if (l < r) {
            int m = (l + r) / 2;
            mergeSort(arr, l, m);
            mergeSort(arr, m + 1, r);
            merge(arr, l, m, r);
        }
    }

    static void merge(int[] arr, int l, int m, int r) {
        int[] left = Arrays.copyOfRange(arr, l, m + 1);
        int[] right = Arrays.copyOfRange(arr, m + 1, r + 1);

        int i = 0, j = 0, k = l;

        while (i < left.length && j < right.length) {
            if (left[i] <= right[j])
                arr[k++] = left[i++];
            else
                arr[k++] = right[j++];
        }

        while (i < left.length)
            arr[k++] = left[i++];

        while (j < right.length)
            arr[k++] = right[j++];
    }
}

// =======================
// GREEDY: ACTIVITY SELECTION
// =======================
class ActivitySelection {
    static void selectActivities(int[] start, int[] end) {
        int n = start.length;
        System.out.println("Selected Activities:");

        int i = 0;
        System.out.println("Activity 0");

        for (int j = 1; j < n; j++) {
            if (start[j] >= end[i]) {
                System.out.println("Activity " + j);
                i = j;
            }
        }
    }
}

// FIX 3: All the following classes were declared AFTER CampusFlow's closing brace.
//         They are now placed BEFORE the main class so Java can compile them.

// =======================
// BELLMAN FORD
// =======================
class BellmanFord {

    static void shortestPath(int[][] graph, int src) {

        int V = graph.length;
        int[] dist = new int[V];

        Arrays.fill(dist, 9999);
        dist[src] = 0;

        for (int k = 1; k < V; k++) {
            for (int i = 0; i < V; i++) {
                for (int j = 0; j < V; j++) {
                    if (graph[i][j] != 0 &&
                            dist[i] != 9999 &&
                            dist[i] + graph[i][j] < dist[j]) {
                        dist[j] = dist[i] + graph[i][j];
                    }
                }
            }
        }

        System.out.println("Bellman Ford:");
        System.out.println(Arrays.toString(dist));
    }
}

// =======================
// FLOYD WARSHALL
// =======================
class FloydWarshall {

    static final int INF = 9999;

    static void shortestPaths(int[][] graph) {

        int V = graph.length;
        int[][] dist = new int[V][V];

        for (int i = 0; i < V; i++)
            dist[i] = graph[i].clone();

        for (int k = 0; k < V; k++)
            for (int i = 0; i < V; i++)
                for (int j = 0; j < V; j++)
                    // FIX 4: Guard against INF + INF overflow in Floyd-Warshall
                    if (dist[i][k] != INF && dist[k][j] != INF &&
                            dist[i][k] + dist[k][j] < dist[i][j])
                        dist[i][j] = dist[i][k] + dist[k][j];

        System.out.println("Floyd Warshall:");
        for (int i = 0; i < V; i++)
            System.out.println(Arrays.toString(dist[i]));
    }
}

// =======================
// QUICK SORT
// =======================
class QuickSort {

    static void quickSort(int arr[], int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    static int partition(int arr[], int low, int high) {
        int pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }
}

// =======================
// HEAP SORT
// =======================
class HeapSort {

    static void heapify(int arr[], int n, int i) {
        int largest = i;
        int l = 2 * i + 1;
        int r = 2 * i + 2;

        if (l < n && arr[l] > arr[largest])
            largest = l;

        if (r < n && arr[r] > arr[largest])
            largest = r;

        if (largest != i) {
            int temp = arr[i];
            arr[i] = arr[largest];
            arr[largest] = temp;

            heapify(arr, n, largest);
        }
    }

    static void sort(int arr[]) {
        int n = arr.length;

        for (int i = n / 2 - 1; i >= 0; i--)
            heapify(arr, n, i);

        for (int i = n - 1; i > 0; i--) {
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

            heapify(arr, i, 0);
        }
    }
}

// =======================
// KNAPSACK (0/1 DP)
// =======================
class Knapsack {

    static int solve(int W, int wt[], int val[], int n) {
        int dp[][] = new int[n + 1][W + 1];

        for (int i = 0; i <= n; i++) {
            for (int w = 0; w <= W; w++) {
                if (i == 0 || w == 0)
                    dp[i][w] = 0;
                else if (wt[i - 1] <= w)
                    dp[i][w] = Math.max(
                            val[i - 1] + dp[i - 1][w - wt[i - 1]],
                            dp[i - 1][w]);
                else
                    dp[i][w] = dp[i - 1][w];
            }
        }

        return dp[n][W];
    }
}

// =======================
// LIS (Longest Increasing Subsequence)
// =======================
class LIS {

    static int find(int arr[]) {
        int n = arr.length;
        int lis[] = new int[n];

        Arrays.fill(lis, 1);

        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (arr[i] > arr[j] && lis[i] < lis[j] + 1)
                    lis[i] = lis[j] + 1;
            }
        }

        int max = 0;
        for (int x : lis)
            max = Math.max(max, x);

        return max;
    }
}

// =======================
// MAIN CLASS
// =======================
public class CampusFlow {

    public static void main(String[] args) {

        // ================= BST =================
        System.out.println("\n--- Facility BST ---");
        FacilityBST bst = new FacilityBST();
        bst.root = bst.insert(bst.root, 3, "Lab");
        bst.root = bst.insert(bst.root, 1, "Classroom");
        bst.root = bst.insert(bst.root, 5, "Auditorium");

        bst.inorder(bst.root);

        // ================= GRAPH + BFS =================
        System.out.println("\n--- Campus Graph BFS ---");
        Graph g = new Graph(5);
        g.addEdge(0, 1);
        g.addEdge(0, 2);
        g.addEdge(1, 3);
        g.addEdge(2, 4);

        g.bfs(0);

        // FIX 5: DFS call was floating outside main() — now properly placed here
        System.out.println("\n--- DFS ---");
        boolean[] visited = new boolean[5];
        g.dfs(0, visited);
        System.out.println();

        // ================= DIJKSTRA =================
        System.out.println("\n--- Shortest Path (Dijkstra) ---");
        int[][] graph = {
            {0, 2, 0, 1, 0},
            {2, 0, 3, 2, 0},
            {0, 3, 0, 0, 1},
            {1, 2, 0, 0, 3},
            {0, 0, 1, 3, 0}
        };

        Dijkstra.shortestPath(graph, 0);

        // FIX 6: Bellman Ford call moved inside main()
        System.out.println("\n--- Bellman Ford ---");
        BellmanFord.shortestPath(graph, 0);

        // FIX 7: Floyd Warshall call moved inside main()
        System.out.println("\n--- Floyd Warshall ---");
        int INF = 9999;
        int fw[][] = {
            {0,   2,   INF, 1,   INF},
            {2,   0,   3,   2,   INF},
            {INF, 3,   0,   INF, 1  },
            {1,   2,   INF, 0,   3  },
            {INF, INF, 1,   3,   0  }
        };

        FloydWarshall.shortestPaths(fw);

        // ================= MERGE SORT =================
        System.out.println("\n--- Sorted Bookings (Merge Sort) ---");
        int[] bookings = {5, 2, 8, 1, 3};
        BookingSorter.mergeSort(bookings, 0, bookings.length - 1);
        System.out.println(Arrays.toString(bookings));

        // FIX 8: Quick Sort call moved inside main()
        System.out.println("\n--- Quick Sort ---");
        int q[] = {10, 7, 8, 9, 1, 5};
        QuickSort.quickSort(q, 0, q.length - 1);
        System.out.println(Arrays.toString(q));

        // FIX 9: Heap Sort call moved inside main()
        System.out.println("\n--- Heap Sort ---");
        int h[] = {12, 11, 13, 5, 6, 7};
        HeapSort.sort(h);
        System.out.println(Arrays.toString(h));

        // ================= GREEDY =================
        System.out.println("\n--- Activity Selection ---");
        int[] start = {1, 3, 0, 5, 8, 5};
        int[] end   = {2, 4, 6, 7, 9, 9};
        ActivitySelection.selectActivities(start, end);

        // FIX 10: Knapsack call moved inside main()
        System.out.println("\n--- Knapsack ---");
        int val[] = {60, 100, 120};
        int wt[]  = {10, 20,  30};
        System.out.println(Knapsack.solve(50, wt, val, 3));

        // FIX 11: LIS call moved inside main()
        System.out.println("\n--- LIS ---");
        int lis[] = {10, 22, 9, 33, 21, 50, 41, 60};
        System.out.println(LIS.find(lis));
    }
}