class Solution {
    public int lengthOfLongestSubstring(String s) {
        if(s.length() == 1) return s.length();
        int left = 0 ;
        int maxLen = 0;
        HashMap<Character, Integer> map = new HashMap<>();
        for(int right = 0 ; right < s.length() ; right++){
            char cur = s.charAt(right);
            while(map.containsKey(cur)){
                map.remove(s.charAt(left));
                left++;
            }
            map.put(cur,1);
            maxLen = Math.max(maxLen, map.size());
        }
        return maxLen;
    }
}