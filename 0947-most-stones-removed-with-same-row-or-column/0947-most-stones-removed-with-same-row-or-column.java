class Solution {

    int parent[];
    int size[];

    public int find(int x){
        if(parent[x]!=x){
            return find(parent[x]);
        }

        return parent[x];
    }

    public void union(int x, int y){
        int parentX = find(x);
        int parentY = find(y);

        if(parentX == parentY){
            return;
        }

        if(size[parentX] >= size[parentY]){
            parent[parentY] = parentX;
            size[parentX] += size[parentY];
        }else{
            parent[parentX] = parentY;
            size[parentY] += size[parentX];
        }
    }

    public int removeStones(int[][] stones) {
        int max = 10001;

        parent = new int[2*max];
        size = new int[2*max];

        for(int i=0; i<2*max; i++){
            parent[i] = i;
            size[i] = 1;
        }

        boolean visited[] = new boolean[2*max];

        for(int stone[]: stones){
            int x = stone[0];
            int y = stone[1] + max;

            union(x, y);
            visited[x] = true;
            visited[y] = true;
        }

        int components = 0;
        for(int i=0; i<2*max; i++){
            if(visited[i] && find(i)==i){
                components++;
            }
        }

        return stones.length - components;
    }
}