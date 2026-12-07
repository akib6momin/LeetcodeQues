class Solution {
    public String truncateSentence(String s, int k) {
        StringBuilder result = new StringBuilder();
        String arr[] = s.split(" ");
        if(arr.length <= k){
            return s;
        }

        for(int i=0; i<k; i++){
            if(i!=0){
                result.append(" ");
            }
            result.append(arr[i]);
        }

        return result.toString();
    }
}