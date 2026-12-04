class Solution {
    public boolean containsDuplicate(int[] nums) {
        HashSet<Integer> set = new HashSet<>();

        for(int i =0; i < nums.length; i++){
            int n = nums[i];
            if(set.contains(n)){
                return true;
            }
            set.add(n);
        }
        return false;
    }
}