class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        Map<Integer, List<Integer>> incoming = new HashMap<>();
        Map<Integer, List<Integer>> outgoing = new HashMap<>();

        for(int from=0; from<graph.length; from++){
            for(int to:graph[from]){
                outgoing.computeIfAbsent(from, k -> new ArrayList<>()).add(to);
                incoming.computeIfAbsent(to, k -> new ArrayList<>()).add(from);
            }
        }

        List<Integer> result = new ArrayList<>();
        boolean[] isSafe = new boolean[graph.length];

        //outputList
        for(int i=0; i<graph.length; i++){
            List<Integer> out = outgoing.getOrDefault(i, List.of());
            if(out.isEmpty()){
                result.add(i);
                isSafe[i] = true;
            }
        }

        for(int i=0; i<result.size(); i++){
            int safeNode = result.get(i);
            List<Integer> in = incoming.getOrDefault(safeNode, List.of());
            for(int j : in){
                if (isSafe[j]) {
                    continue;
                }
                boolean allOutSafe = true;
                for(int o: outgoing.getOrDefault(j, List.of())){
                    if(!isSafe[o]){
                        allOutSafe = false;
                        break;
                    }
                }
                if(allOutSafe) {
                    isSafe[j] = true;
                    result.add(j);
                }
            }
        }
        Collections.sort(result);
        return result;
    }
}