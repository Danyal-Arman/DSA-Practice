/**
 * @param {number[]} nums
 * @return {number}
 */
var longestConsecutive = function(nums) {
    let set = new Set();
    let longest = 0;

    for(let i = 0; i < nums.length; i++){
        set.add(nums[i]);
    }

    for(let num of set){
        let n = num;
      if(!set.has(n - 1)){
        let next = num + 1;
        let count = 1;


        while(set.has(next)){
           count++;
           next++;
        }
       longest = Math.max(longest, count)
    }
      }
    return longest;
};