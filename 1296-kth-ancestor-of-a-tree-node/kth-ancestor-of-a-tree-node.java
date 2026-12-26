class TreeAncestor {
    int rows = 0;
    int cols = 0;
    int[][] ances ;

    public TreeAncestor(int n, int[] parent) {
        rows = n;
        cols = 32-Integer.numberOfLeadingZeros(n);
        ances = new int[rows][cols];
        for(int node = 0;node<n;node++){
            ances[node][0] = parent[node];
        }
        for(int j=1;j<cols;j++){
            for(int node =0;node<n;node++){
                if(ances[node][j-1] != -1){
                    ances[node][j] = ances[ances[node][j-1]][j-1];
                }else{
                    ances[node][j] = -1;
                }
            }
        }
    }
    
    public int getKthAncestor(int node, int k) {
        for(int j=0;j<cols;j++){
            if((k & (1<<j)) != 0){
                node = ances[node][j];

                if(node == -1){
                    return -1;
                }
            }
        }
        return node;
    }
}

/**
 * Your TreeAncestor object will be instantiated and called as such:
 * TreeAncestor obj = new TreeAncestor(n, parent);
 * int param_1 = obj.getKthAncestor(node,k);
 */