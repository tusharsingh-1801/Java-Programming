
class Solution {

    public boolean isCycleDfs(int src, boolean[] vis,
                              boolean[] recP,
                              ArrayList<ArrayList<Integer>> adj) {

        vis[src] = true;
        recP[src] = true;

        for (int v : adj.get(src)) {

            if (!vis[v]) {
                if (isCycleDfs(v, vis, recP, adj)) {
                    return true;
                }
            } else if (recP[v]) {
                return true;
            }
        }

        recP[src] = false;
        return false;
    }

    public void topo(int src, boolean[] vis,
                     Stack<Integer> s,
                     ArrayList<ArrayList<Integer>> adj) {

        vis[src] = true;

        for (int v : adj.get(src)) {
            if (!vis[v]) {
                topo(v, vis, s, adj);
            }
        }

        s.push(src);
    }

    public int[] findOrder(int n, int[][] edges) {

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            int course = edge[0];
            int pre = edge[1];

            adj.get(pre).add(course);
        }

        boolean[] vis = new boolean[n];
        boolean[] recP = new boolean[n];

        for (int i = 0; i < n; i++) {
            if (!vis[i]) {
                if (isCycleDfs(i, vis, recP, adj)) {
                    return new int[0];
                }
            }
        }

        vis = new boolean[n];

        Stack<Integer> s = new Stack<>();

        for (int i = 0; i < n; i++) {
            if (!vis[i]) {
                topo(i, vis, s, adj);
            }
        }

        int[] ans = new int[n];
        int idx = 0;

        while (!s.isEmpty()) {
            ans[idx++] = s.pop();
        }

        return ans;
    }
}
