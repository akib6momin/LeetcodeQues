class Solution {
    public int mostWordsFound(String[] sentences) {
        int max = -1;
        for(String str: sentences){
            max = Math.max(max, str.split(" ").length);
        }

        return max;
    }
}