class Solution {
    public boolean isSumEqual(String firstWord, String secondWord, String targetWord) {
        int first = 0;
        for(char ch : firstWord.toCharArray()){
            int curr = ch-'a';
            first = (first * 10) + curr;
        }

        int second = 0;
        for(char ch : secondWord.toCharArray()){
            int curr = ch-'a';
            second = (second * 10) + curr;
        }

        int target = 0;
        for(char ch : targetWord.toCharArray()){
            int curr = ch-'a';
            target = (target * 10) + curr;
        }


        return (first+second) == target;
    }
}