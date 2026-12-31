class Solution {

    public int minCostConnectPoints(int[][] points) {

        int V = points.length;

        List<int[]>[] adj = new ArrayList[V];

        for (int i = 0; i < V; i++) {
            adj[i] = new ArrayList<>();
        }

        for (int i = 0; i < V; i++) {

            for (int j = i + 1; j < V; j++) {

                int x1 = points[i][0];
                int y1 = points[i][1];

                int x2 = points[j][0];
                int y2 = points[j][1];

                int d = Math.abs(x1 - x2) + Math.abs(y1 - y2);

                adj[i].add(new int[]{j, d});
                adj[j].add(new int[]{i, d});
            }
        }

        return PrimAlgo(adj, V);
    }

    private int PrimAlgo(List<int[]>[] adj, int V) {

        boolean[] visited = new boolean[V];

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[0], b[0])
        );

        pq.offer(new int[]{0, 0});

        int sum = 0;

        while (!pq.isEmpty()) {

            int[] p = pq.poll();

            int wt = p[0];
            int node = p[1];

            if (visited[node]) {
                continue;
            }

            visited[node] = true;
            sum += wt;

            for (int[] neighbour : adj[node]) {

                int adjNode = neighbour[0];
                int edgeWeight = neighbour[1];

                if (!visited[adjNode]) {
                    pq.offer(new int[]{edgeWeight, adjNode});
                }
            }
        }

        return sum;
    }
}