class Solution {
    public boolean isPalindrome(int x) {
        String val = Integer.toString(x);
        if(val.length() <= 1) return true;

        int l = 0;
        int r = val.length() - 1;

        while(l < r){
            if(val.charAt(l) != val.charAt(r)) return false;
            l++;
            r--;
        }
        return true;
    }
}