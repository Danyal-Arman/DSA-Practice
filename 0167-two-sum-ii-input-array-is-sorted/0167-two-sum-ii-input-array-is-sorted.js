/**
 * @param {number[]} numbers
 * @param {number} target
 * @return {number[]}
 */
var twoSum = function(numbers, target) {
    let l = 0;
    let r = numbers.length - 1;
    let arr = []

    while(l < r){
        let sum = numbers[l] + numbers[r]
        if(sum > target){
            r--;
        }else if(sum < target){
            l++;
        }else{
            arr.push(l + 1);
            arr.push(r + 1);
            return arr
        }
    };
};