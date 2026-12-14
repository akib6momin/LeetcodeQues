class Solution {

    int parent[];

    public int find(int x){
        if(parent[x]!=x){
            return find(parent[x]);
        }

        return parent[x];
    }

    public void union(int x, int y){
        int parentX = find(x);
        int parentY = find(y);

        if(parentX == parentY) return;

        if(parentX < parentY){
            parent[parentY] = parentX;
        }else{
            parent[parentX] = parentY;
        }
    }
    
    public String smallestEquivalentString(String s1, String s2, String baseStr) {
        parent = new int[26];

        for(int i=0; i<26; i++){
            parent[i] = i;
        }

        for(int i=0; i<s1.length(); i++){
            int first = s1.charAt(i) - 'a';
            int second = s2.charAt(i) - 'a';

            union(first, second);
        }

        StringBuilder result = new StringBuilder();
        for(char ch : baseStr.toCharArray()){
            int curr = find(ch-'a');
            char c = (char)(curr + 'a');
            result.append(c);
        }

        return result.toString();
    }
}