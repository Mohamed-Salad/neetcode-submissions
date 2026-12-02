class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> res = new ArrayList<>();
        HashMap<String,List<String>> store = new HashMap<>();
        for(String keyword:strs){
            char[] breakdown = keyword.toCharArray();
            Arrays.sort(breakdown);
            String key = new String(breakdown);
            if(!store.containsKey(key)){
                store.put(key,new ArrayList<>());
                store.get(key).add(keyword);
            }
            else{
            store.get(key).add(keyword);
            }
        }
    return new ArrayList<>(store.values());
    }
}
