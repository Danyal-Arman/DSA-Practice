/**
 * @param {number} target
 * @param {number[]} nums
 * @return {number}
 */
var minSubArrayLen = function(target, nums) {
    let minLength = Number.MAX_VALUE;
    let l = 0;
    let sum = 0;

    for(let r = 0; r < nums.length; r++){
       sum += nums[r];

       while(sum >= target){
        minLength = Math.min(minLength, r - l + 1);
        sum -= nums[l];
        l++;
       }
    }
    return minLength === Number.MAX_VALUE ? 0 : minLength;
};