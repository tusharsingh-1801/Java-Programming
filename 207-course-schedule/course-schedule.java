class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        int[] indegree = new int[numCourses];
        for(int i =0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }
        for(int[] pre:prerequisites){
            int courses = pre[0];
            int prerequisite = pre[1];
            adj.get(prerequisite).add(courses);
            indegree[courses]++;
        }
        Queue<Integer> q = new LinkedList<>();
        for(int i =0;i<numCourses;i++){
            if(indegree[i]==0){
                q.add(i);
            }
        }
        int count = 0;
        while(!q.isEmpty()){
            int curr = q.poll();
            count++;
            for(int neigh:adj.get(curr)){
                indegree[neigh]--;
                if(indegree[neigh]== 0){
                    q.add(neigh);
                }
            }
        }
        return count == numCourses;
    }
}