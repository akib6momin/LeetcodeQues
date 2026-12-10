class Solution {
    public boolean areOccurrencesEqual(String s) {
        int freq = 0;
        HashMap<Character, Integer> map = new HashMap<>();
        for(char ch : s.toCharArray()){
            map.put(ch, map.getOrDefault(ch, 0)+1);
            freq = Math.max(freq, map.get(ch));
        }

        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if(entry.getValue()!=freq){
                return false;
            }
        }

        return true;
    }
}