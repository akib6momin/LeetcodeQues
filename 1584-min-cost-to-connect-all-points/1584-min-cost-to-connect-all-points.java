class Solution {

    class Pair{
        int node;
        int weight;

        public Pair(int node, int weight){
            this.node = node;
            this.weight = weight;
        }
    }

    public int manhattanDistance(int[][] points, int p1, int p2){
        return Math.abs(points[p1][0] - points[p2][0]) + Math.abs(points[p1][1] - points[p2][1]);
    }

    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        boolean visited[] = new boolean[n];
        PriorityQueue<Pair> pq = new PriorityQueue<>((a, b) -> a.weight - b.weight);
        int mst = 0;

        pq.offer(new Pair(0, 0));

        while(!pq.isEmpty()){
            Pair p = pq.poll();
            int node = p.node;
            int weight = p.weight;

            if(visited[node]) continue;

            visited[node] = true;
            mst += weight;

            for(int i=0; i<n; i++){
                int distance = manhattanDistance(points, node, i);
                pq.offer(new Pair(i, distance));
            }
        }

        return mst;
    }
}