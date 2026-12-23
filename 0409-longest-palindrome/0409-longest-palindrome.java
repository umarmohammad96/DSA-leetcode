class Solution {
    public int longestPalindrome(String s) {
        HashMap<Character,Integer> map = new HashMap<>();
        for(int i = 0 ; i < s.length() ; i++) map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
        int maxLen = 0;
        boolean hasOdd = false;
        for (int count : map.values()) {
            if(count % 2 == 0){
                maxLen += count;
            }
            else {
                maxLen+=count - 1;
                hasOdd = true;
            }
        }
        return hasOdd ? maxLen+1 : maxLen;
    }
}