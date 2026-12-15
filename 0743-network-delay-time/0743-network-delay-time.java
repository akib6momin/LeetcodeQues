class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        ArrayList<ArrayList<int[]>> adj = new ArrayList<>();

        for(int i=0; i<n+1; i++){
            adj.add(new ArrayList<>());
        }

        int dist[] = new int[n+1];
        Arrays.fill(dist, Integer.MAX_VALUE);

        for(int edge[] : times){
            int u = edge[0];
            int v = edge[1];
            int w = edge[2];

            adj.get(u).add(new int[]{v, w});
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> a[1] - b[1]);
        pq.offer(new int[]{k, 0});

        dist[k] = 0;

        while(!pq.isEmpty()){
            int curr[] = pq.poll();
            int u = curr[0];
            int uw = curr[1];

            if(uw > dist[u]){
                continue;
            }

            for(int neighbors[] : adj.get(u)){
                int v = neighbors[0];
                int vw = neighbors[1];

                int distance = uw + vw;
                if(distance < dist[v]){
                    dist[v] = distance;
                    pq.offer(new int[]{v, distance});
                }
            }
        }

        int result = 0;
        for(int i=1; i<dist.length; i++){
            if(dist[i]==Integer.MAX_VALUE){
                return -1;
            }

            result = Math.max(result, dist[i]);
        }

        return result;
    }
}