class Solution {
    public int[] smallestRange(List<List<Integer>> nums) {
        int range[] = new int[2];
        Arrays.fill(range, -1);

        int max = Integer.MIN_VALUE;
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> a[0]-b[0]);

        for(int i=0; i<nums.size(); i++){
            minHeap.offer(new int[]{nums.get(i).get(0), i, 0});
            max = Math.max(max, nums.get(i).get(0));
        }

        while(minHeap.size() == nums.size()){
            int curr[] = minHeap.poll();
            int min = curr[0];

            if(range[0]==-1 && range[1]==-1){
                range[0] = min;
                range[1] = max;
            }else{
                if(max-min < range[1]-range[0] || (max-min == range[1]-range[0] && min < range[0])){
                    // in above if the second condition included beacuse the problem is asked for the smalleest value at the start of range if the range is same 
                    range[0]=min;
                    range[1]=max;
                }
            }

            int i = curr[1];
            int newj = curr[2]+1;

            if(newj < nums.get(i).size()){
                minHeap.offer(new int[]{nums.get(i).get(newj), i, newj});
                max = Math.max(max, nums.get(i).get(newj));
            }
        }

        return range;
    }
}