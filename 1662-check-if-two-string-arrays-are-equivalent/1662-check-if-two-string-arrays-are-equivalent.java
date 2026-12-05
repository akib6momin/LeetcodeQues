class Solution {
    public boolean arrayStringsAreEqual(String[] word1, String[] word2) {
        StringBuilder str1 = new StringBuilder();
        StringBuilder str2 = new StringBuilder();

        for(String str: word1){
            str1.append(str);
        }

        for(String str: word2){
            str2.append(str);
        }

        if(str1.length() != str2.length()){
            return false;
        }

     
        for(int i=0; i<str1.length(); i++){
            if(str1.charAt(i)!=str2.charAt(i)){
                return false;
            }
        }

        return true;
    }
}