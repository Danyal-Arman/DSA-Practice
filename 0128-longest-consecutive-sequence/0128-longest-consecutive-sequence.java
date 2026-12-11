class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        int count = 0;
        int maxCount = 0;

        for(int i = 0; i <nums.length; i++){
            set.add(nums[i]);
        }

       for(int num : set){
        int current = num;
        if(!set.contains(num - 1)){
        count++;
        while(set.contains(current + 1)){
          count++;
          current++;
        }
       maxCount = Math.max(maxCount, count);
       count = 0;
        }
       }
       return maxCount;
    }
}