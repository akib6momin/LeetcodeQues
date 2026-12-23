// using Dijkstra
// class Solution {
//     public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
//         ArrayList<ArrayList<int[]>> adj = new ArrayList<>();

//         for(int i=0; i<n; i++){
//             adj.add(new ArrayList<>());
//         }

//         int dist[] = new int[n];
//         Arrays.fill(dist, Integer.MAX_VALUE);
//         dist[src] = 0;

//         for(int edge[] : flights){
//             int u = edge[0];
//             int v = edge[1];
//             int w = edge[2];

//             adj.get(u).add(new int[]{v, w});
//         }

//         Queue<int[]> pq = new LinkedList<>();
//         pq.offer(new int[]{src, 0, 0});
//         while(!pq.isEmpty()){
//             int curr[] = pq.poll();
//             int u = curr[0];
//             int uw = curr[1];
//             int cnt = curr[2];

//             if(cnt > k){
//                 continue;
//             }

//             for(int neighbor[] : adj.get(u)){
//                 int v = neighbor[0];
//                 int vw = neighbor[1];

//                 int distance = uw + vw;
//                 if(distance < dist[v]){
//                     pq.offer(new int[]{v, distance, cnt+1});
//                     dist[v] = distance;
//                 }
//             }
//         }

//         return dist[dst] == Integer.MAX_VALUE ? -1 : dist[dst];

//     }
// }

// using bellman-ford
class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        
        int price[] = new int[n];
        Arrays.fill(price, Integer.MAX_VALUE);

        price[src] = 0;

        for(int i=0; i<k+1; i++){
            int temp[] = price.clone();
            for(int flight[] : flights){
                int from = flight[0];
                int to = flight[1];
                int p = flight[2];

                if(price[from] != Integer.MAX_VALUE && temp[to] > price[from] + p){
                    temp[to] = price[from] + p;
                }
            }
            price = temp.clone();
        }

        if(price[dst]==Integer.MAX_VALUE){
            return -1;
        }

        return price[dst];

    }
}