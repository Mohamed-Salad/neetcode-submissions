class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> res = new HashMap<>();
        for(int i =0;i<nums.length; i++){
            int find = target - nums[i];
            if(res.containsKey(find)&& res.get(find) != i){
                return new int [] {res.get(find), i};

            }
            else{
                res.put(nums[i],i);
            }
        }
    return new int [] {};}
}
