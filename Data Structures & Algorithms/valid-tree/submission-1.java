class Solution {
    private Set<Integer> visited = new HashSet<>();
    private Map<Integer, List<Integer>> map = new HashMap<>();

    public boolean validTree(int n, int[][] edges) {
        for(int i = 0; i < n; i ++) {
            map.put(i, new ArrayList<>());
        }
        for(int[] edge: edges){
            map.get(edge[0]).add(edge[1]);
            map.get(edge[1]).add(edge[0]);
        }
        return dfs(0, -1) && (visited.size() == n);
    }
    
    private boolean dfs(int i, int prev) {
        if(visited.contains(i)) return false;
        visited.add(i);
        for(int j : map.get(i)) {
            if(j == prev) continue;
            if(!dfs(j, i)) return false;
        }
        return true;
    }

}
