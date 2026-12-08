class Solution {
    public int totalFruit(int[] fruits) {
        int left = 0;
        int maxLength = 0;

        Map<Integer, Integer> map = new HashMap<>();

        for(int right = 0; right < fruits.length; right++){
            int val1 = fruits[right];

            map.put(val1, map.getOrDefault(val1, 0) + 1);

            while(map.size() > 2){
                int val2 = fruits[left];
                map.put(val2, map.get(val2) - 1);
                if(map.get(val2) == 0){
                   map.remove(val2);
                }
                left++;
            }
            maxLength = Math.max(maxLength, right - left + 1);
        }
        return maxLength;
    }
}