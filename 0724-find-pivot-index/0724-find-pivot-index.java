class Solution {
    public int pivotIndex(int[] nums) {
        int prefixSum = 0;
            int leftSum = 0;
            int rightSum = 0;

        for(int i = 0; i< nums.length; i++){
            prefixSum += nums[i];
        }
        for(int i = 0; i<nums.length; i++){

            if(i > 0){
                leftSum += nums[i - 1];
            } 
            rightSum = prefixSum - leftSum - nums[i];

            if(leftSum == rightSum){
                return i;
            }
        }
        return -1;
    }
}