class Solution {
    public int pivotIndex(int[] nums) {
        int prefixSum = 0;
        
        for(int num: nums){
            prefixSum += num;
        }

        int leftSum = 0;
        for(int i = 0; i < nums.length; i++){
            int rightSum = 0;
            if(i > 0){
                leftSum += nums[i - 1];
            }
            rightSum = prefixSum - (leftSum + nums[i]);
            if(leftSum == rightSum){
                return i;
            }
        }
        return -1;
    }
}