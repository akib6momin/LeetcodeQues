class Solution {

    class Pair{
        String s;
        int cnt;

        public Pair(String s, int cnt){
            this.s = s;
            this.cnt = cnt;
        }
    }

    public List<String> topKFrequent(String[] words, int k) {
        PriorityQueue<Pair> pq = new PriorityQueue<>((a, b) -> {
            if (a.cnt != b.cnt) {
                return a.cnt - b.cnt;
            }
            return b.s.compareTo(a.s);
        });

        HashMap<String, Integer> map = new HashMap<>();
        for(String word: words){
            map.put(word, map.getOrDefault(word, 0)+1);
        }

        for(Map.Entry<String, Integer> entry : map.entrySet()){
            if(pq.size() < k){
                pq.offer(new Pair(entry.getKey(), entry.getValue()));
            }else{
                Pair p = pq.peek();
                if(entry.getValue() > p.cnt || (entry.getValue() == p.cnt && entry.getKey().compareTo(p.s) < 0)){
                    pq.poll();
                    pq.offer(new Pair(entry.getKey(), entry.getValue()));
                }
            }
        }

        List<String> result = new ArrayList<>();
        while(!pq.isEmpty()){
            Pair p = pq.poll();
            result.add(p.s);
        }

        int left = 0;
        int right = result.size()-1;
        while(left<right){
            String temp = result.get(left);
            result.set(left, result.get(right));
            result.set(right, temp);

            left++;
            right--;
        }

        return result;
    }
}