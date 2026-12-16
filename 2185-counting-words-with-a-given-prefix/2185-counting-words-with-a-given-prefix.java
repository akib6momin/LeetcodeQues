class Solution {
    public int prefixCount(String[] words, String pref) {
        int pLen = pref.length();
        int result = 0;
        for(String str : words){
            if(str.length() >= pLen){
                String sub = str.substring(0, pLen);
                if(sub.equals(pref)){
                    result++;
                }
            }
        }

        return result;
    }
}