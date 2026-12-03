class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        int[] indegree = new int[numCourses];
        List<List<Integer>> adj = new ArrayList<>();
        for(int i = 0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }
        int n = prerequisites.length;
        for(int i = 0;i<n;i++){
           int a = prerequisites[i][0];
           int b = prerequisites[i][1];
           adj.get(b).add(a);
           indegree[a]++;
        }
        Queue<Integer> q = new LinkedList<>();
        for(int i = 0;i<numCourses;i++){
            if(indegree[i] == 0){
                q.offer(i);
            }
        }
        int count = 0;
        while(!q.isEmpty()){
            int curr = q.poll();
            count++;
            for(int val : adj.get(curr)){
                indegree[val]--;
                if(indegree[val] == 0){
                    q.offer(val);
                }
            }
        }
        return count == numCourses;

    }
}