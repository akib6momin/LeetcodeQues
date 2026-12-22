class Solution {
    public int swimInWater(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;

        int time[][] = new int[rows][cols];

        for(int i=0; i<rows; i++){
            Arrays.fill(time[i], Integer.MAX_VALUE);
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>((a,b) -> Integer.compare(a[2], b[2]));
        pq.offer(new int[]{0, 0, grid[0][0]});

        time[0][0] = grid[0][0];

        int dr[] ={-1, 0, 1, 0};
        int dc[] ={0, -1, 0, 1};

        while(!pq.isEmpty()){
            int cell[] = pq.poll();
            int row = cell[0];
            int col = cell[1];
            int maxTime = cell[2];

            if(row == rows-1 && col == cols-1){
                return maxTime;
            }

            for(int i=0; i<4; i++){
                int nRow = dr[i] + row;
                int nCol = dc[i] + col;

                if(nRow < 0 || nRow >= rows || nCol < 0 || nCol >= cols){
                    continue;
                }

                int newTime = Math.max(maxTime, grid[nRow][nCol]);
                if(newTime < time[nRow][nCol]){
                    time[nRow][nCol] = newTime;
                    pq.offer(new int[]{nRow, nCol, newTime});
                }
            }
        }

        return -1;
    }
}