class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashMap<Integer, Integer> res = new HashMap<>();

        for(int i = 0; i<nums.length; i++){
            if(res.containsKey(nums[i])){
                return true;
            }
            res.put(nums[i],i);
        }
    return false;}
}