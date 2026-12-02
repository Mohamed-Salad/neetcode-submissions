class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int counter =0 ; 
        int max = 0;
        HashMap<Integer,Integer> freq = new HashMap<>();
        List<Integer> [] store = new List[nums.length+1];
        // as this question wants you to know frequency count of each entry start by storing in a map
        // where the key is the index and the value is the count
        for(int value: nums) freq.put(value,freq.getOrDefault(value,0)+1);
        // next organise the map for better retrieval and avoid multiple reads while extracting through
        //using a list to re-enact a bucket where inedx of list is the countvalue of above and the indexKey 
        // is now the value to be put inside
        for(int key: freq.keySet()){
            int value = freq.get(key);
            if(store[value]==null){
                store[value] = new ArrayList<>();
            }
            store[value].add(key);
        }
        int [] res = new int [k];
        int index = 0 ;
        for (int i = nums.length ; i>=1 && index<k;i-- ){
            if(store[i]== null) continue;
            for(int number : store[i]){
                if(index == k)break;
                res[index++]=number;
            }
        }

    return res;}
}
