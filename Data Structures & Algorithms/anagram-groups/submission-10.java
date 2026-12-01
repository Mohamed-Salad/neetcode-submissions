class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> res = new ArrayList<>();
        HashMap <String, List<String>> sort = new HashMap<>();
        for(String words : strs){
            char[] chars = words.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);   // turn it back into a String
           if(!sort.containsKey(key)){
            sort.put(key,new ArrayList<>());
            sort.get(key).add(words);
           }
           else{
            sort.get(key).add(words);
           }
        }
    return new ArrayList<>(sort.values());
    }
}
