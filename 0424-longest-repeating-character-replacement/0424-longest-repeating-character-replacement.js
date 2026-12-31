/**
 * @param {string} s
 * @param {number} k
 * @return {number}
 */
var characterReplacement = function(s, k) {
    let l = 0;
    let maxFreq = 0; 
    let maxLength = 0;
    const map = new Map();

    for(let r = 0; r < s.length; r++){
       const chr = s.charAt(r);

       map.set(chr, (map.get(chr) || 0) + 1)
       maxFreq = Math.max(maxFreq, map.get(chr))

       let replacement = (r - l + 1) - maxFreq;

       if(replacement > k){
        const chl = s.charAt(l);
        map.set(chl, map.get(chl) - 1);
        l++;
        replacement = (r - l + 1);
       }
    maxLength = Math.max(maxLength, (r - l + 1))
    }
    return maxLength;
};