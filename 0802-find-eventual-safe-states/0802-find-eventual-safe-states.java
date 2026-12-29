class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        int n = graph.length;
        int[] safe = new int[n];
        List<Integer> result = new ArrayList<>();

        for(int i=0; i<n; i++){
            if(isSafe(i, graph, safe)){
                result.add(i);
            }
        }

        return result;
    }

    public boolean isSafe(int node, int[][] graph, int[] safe){
        if(safe[node] != 0){
            return safe[node] == 2;
        }

        safe[node] = 1;
        for(int next : graph[node]){
            if(!isSafe(next, graph, safe)){
                return false;
            }
        }

        safe[node] = 2;
        return true;
    }
}