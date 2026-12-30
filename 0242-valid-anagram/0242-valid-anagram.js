/**
 * @param {string} s
 * @param {string} t
 * @return {boolean}
 */
var isAnagram = function(s, t) {
    const map = new Map();
    
    if(s.length !== t.length) return false;

    for(let i = 0; i < s.length; i++){
          const char = s.charAt(i);

          map.set(char, (map.get(char) || 0) + 1)
    }

    for(let j = 0; j < t.length; j++){
      const char = t.charAt(j);

      if(!map.has(char)) return false;

      map.set(char, map.get(char) - 1);
      if(map.get(char) == 0){
        map.delete(char);
      }
    }
    return map.size === 0;
};