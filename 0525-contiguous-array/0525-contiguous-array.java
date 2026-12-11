class Solution {
    public int findMaxLength(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        int prefixSum = 0;
        int maxLength = 0;
        map.put(0, -1);

        for(int right = 0; right < nums.length; right++){
            if(nums[right] == 0){
                prefixSum--;
            }else{
                prefixSum++;
            }

            if(map.containsKey(prefixSum)){
                int length = right - map.get(prefixSum);
                maxLength = Math.max(maxLength, length);
            }else{
            map.put(prefixSum, right);
            }
        }
        return maxLength;
    }
}