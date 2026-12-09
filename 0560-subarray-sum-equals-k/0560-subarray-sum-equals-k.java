class Solution {
    public int subarraySum(int[] nums, int k) {
        int prefixSum = 0;
        Map<Integer, Integer> map= new HashMap<>();
        map.put(0,1);
        int count = 0;

        for(int i = 0; i < nums.length; i++){
            prefixSum += nums[i];


            int needed = prefixSum - k;

            if(map.containsKey(needed)){
                count += map.get(needed);
            }
            map.put(prefixSum, map.getOrDefault(prefixSum, 0) + 1);
        
        }
        return count;
    }
}