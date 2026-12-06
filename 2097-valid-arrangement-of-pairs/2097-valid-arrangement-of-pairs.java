class Solution {
    Map<Integer, List<Integer>> map = new HashMap<>();
    Stack<Integer> st = new Stack<>();
    List<Integer> ans = new ArrayList<>();
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Integer> outDegree = new HashMap<>();
        Map<Integer, Integer> inDegree = new HashMap<>();
        for (int i = 0; i < pairs.length; i++) {
            map.putIfAbsent(pairs[i][0], new ArrayList<>());
            map.get(pairs[i][0]).add(pairs[i][1]);
            outDegree.put(pairs[i][0],
                outDegree.getOrDefault(pairs[i][0], 0) + 1);
            inDegree.put(pairs[i][1],
                inDegree.getOrDefault(pairs[i][1], 0) + 1);
        }
        int start = pairs[0][0];
        for (int node : outDegree.keySet()) {
            int out = outDegree.getOrDefault(node, 0);
            int in = inDegree.getOrDefault(node, 0);
            if (out - in == 1) {
                start = node;
                break;
            }
        }

        dfs(start);

        Collections.reverse(ans);
        int[][] result = new int[pairs.length][2];
        for (int i = 0; i < ans.size() - 1; i++) {
            result[i][0] = ans.get(i);
            result[i][1] = ans.get(i + 1);
        }
        return result;
    }

    public void dfs(int node) {
        List<Integer> list = map.get(node);

        while (list != null && !list.isEmpty()) {
            int next = list.remove(list.size() - 1);
            dfs(next);
        }

        ans.add(node);
    }
}