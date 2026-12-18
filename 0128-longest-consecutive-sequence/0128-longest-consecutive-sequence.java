class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        int maxLength = 0;

        for(int num: nums){
            set.add(num);
        }

        for(int num: set){
            int current = num;
            int count = 0;
            if(!set.contains(num - 1)){
            count++;
            while(set.contains(current + 1)){
                current++;
                count++;
            }
            maxLength = Math.max(maxLength, count);
            }
        }
        return maxLength;
    }
}