class Solution {
    public int minimumRecolors(String blocks, int k) {
        int ans = Integer.MAX_VALUE;
        int WCnt = 0;

        for(int i=0; i<k; i++){
            if(blocks.charAt(i)=='W'){
                WCnt++;
            }
        }

        ans = Math.min(ans, WCnt);

        for(int i=k; i<blocks.length(); i++){
            if(blocks.charAt(i)=='W'){
                WCnt++;
            }

            if(blocks.charAt(i-k)=='W'){
                WCnt--;
            }

            if(WCnt==0){
                return 0;
            }

            ans = Math.min(ans, WCnt);
        }

        return ans;
    }
}