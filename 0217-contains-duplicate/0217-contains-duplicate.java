class Solution {
    public boolean containsDuplicate(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();

        for(int i =0; i < nums.length; i++){
            int n = nums[i];
            map.put(n, map.getOrDefault(n, 0) + 1);
            if(map.get(n) > 1){
                return true;
            }
        }
        return false;
    }
}