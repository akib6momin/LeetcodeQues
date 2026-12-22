class Solution {
    public int minimumEffortPath(int[][] heights) {
        int rows = heights.length;
        int cols = heights[0].length;

        int dr[] = {-1, 0, 1, 0};
        int dc[] = {0, -1, 0, 1};

        int dist[][] = new int[rows][cols];
        for(int i=0; i<rows; i++){
            Arrays.fill(dist[i], Integer.MAX_VALUE);
        }

        dist[0][0] = 0;

        PriorityQueue<int[]> q = new PriorityQueue<>((a,b) -> Integer.compare(a[2], b[2]));
        q.offer(new int[]{0, 0, 0});

        while(!q.isEmpty()){
            int cell[] = q.poll();
            int row = cell[0];
            int col = cell[1];
            int diff = cell[2];

            if(row==rows-1 && col==cols-1){
                return diff;
            }

            for(int i=0; i<4; i++){
                int nRow = row + dr[i];
                int nCol = col + dc[i];
            
                
                if(nRow<0 || nRow>=rows || nCol <0 || nCol>=cols){
                    continue;
                }
                
                int d = Math.abs(heights[row][col]-heights[nRow][nCol]);
                int newDiff = Math.max(diff, d);
                
                if(newDiff < dist[nRow][nCol]){
                    dist[nRow][nCol] = newDiff;
                    q.offer(new int[]{nRow, nCol, newDiff});
                }
            }
        }

        return -1;
    }

    
}