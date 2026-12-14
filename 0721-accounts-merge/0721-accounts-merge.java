class Solution {
    int parent[];
    int size[];
    HashMap<String, Integer> mailMap;

    public int find(int x){
        if(parent[x]!=x){
            return find(parent[x]);
        }

        return parent[x];
    }

    public void union(int x, int y){
        int parentX = find(x);
        int parentY = find(y);

        if(parentX == parentY){
            return;
        }

        if(size[parentY] < size[parentX]){
            parent[parentY] = parentX;
            size[parentX] += size[parentY];
        }else{
            parent[parentX] = parentY;
            size[parentY] += size[parentX];
        }
    }

    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        int n = accounts.size();
        parent = new int[n];
        size = new int[n];
        mailMap = new HashMap<>();

        for(int i=0; i<n; i++){
            parent[i] = i;
            size[i] = 1;
        }

        for(int i=0; i<accounts.size(); i++){
            List<String> list = accounts.get(i);
            for(int j=1; j<list.size(); j++){
                String mail = list.get(j);
                if(mailMap.containsKey(mail)){
                    union(i, mailMap.get(mail));
                }else{
                    mailMap.put(mail, i);
                }
            }
        }

        HashMap<Integer, List<String>> parentMap = new HashMap<>();
        for(Map.Entry<String, Integer> entry: mailMap.entrySet()){
            String mail = entry.getKey();
            int root = find(mailMap.get(mail)); // find beacuse we are storing the current parent and after modification we are not updating its parent so to get updated we have to use find.

            parentMap.putIfAbsent(root, new ArrayList<>());
            parentMap.get(root).add(mail);
        }

        List<List<String>> result = new ArrayList<>();

        for (Map.Entry<Integer, List<String>> entry : parentMap.entrySet()) {
            int root = entry.getKey();

            List<String> emails = entry.getValue();
            Collections.sort(emails);

            List<String> account = new ArrayList<>();

            // Get account holder's name
            account.add(accounts.get(root).get(0));

            account.addAll(emails);

            result.add(account);
        }

        return result;
    }
}