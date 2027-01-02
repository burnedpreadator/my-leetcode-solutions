class Solution {
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        int rows = graph.length;
        int target = rows-1;
        Map<Integer, List<List<Integer>>> dp = new HashMap<>();
        return possiblePath(0, graph, target, dp);
    }

    public List<List<Integer>> possiblePath(int r, int[][]graph, int target, Map<Integer, List<List<Integer>>> dp){
        if (dp.containsKey(r)) {
            return dp.get(r);
        }

        List<List<Integer>> paths = new ArrayList<>();
        if (r == target) {
            paths.add(List.of(target));
            dp.put(r, paths);
            return paths;
        }

        for(int c: graph[r]){
            for (List<Integer> subPath : possiblePath(c, graph, target, dp)){
                List<Integer> fullPath = new ArrayList<>();
                fullPath.add(r);
                fullPath.addAll(subPath);
                paths.add(fullPath);
            }
        }

        dp.put(r, paths);
        return paths;
    }
}