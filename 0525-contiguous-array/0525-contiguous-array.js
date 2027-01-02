/**
 * @param {number[]} nums
 * @return {number}
 */
var findMaxLength = function(nums) {
    let sum = 0;
    let maxLength = 0;
    let map = new Map();
    map.set(0, -1)

    for(let i = 0; i < nums.length; i++){
        
        if(nums[i] === 0){
          sum--;
        }else{
          sum++;
        }
        if(map.has(sum)){
            let length = i - map.get(sum);
            maxLength = Math.max(maxLength, length);
        }else{
            map.set(sum, i)
        }
    }
    return maxLength;
};