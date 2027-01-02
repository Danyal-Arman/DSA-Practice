/**
 * @param {number[]} nums
 * @param {number} k
 * @return {number}
 */
var subarraySum = function(nums, k) {
   let map = new Map();
   let sum = 0;
   let count = 0;
   map.set(0, 1)

   for(let i = 0; i < nums.length; i++){
       sum += nums[i];
       let needed = sum - k;

       if(map.has(needed)){
        count += map.get(needed)
       }
        map.set(sum, (map.get(sum) || 0)+ 1)
       
   }
   return count;
};