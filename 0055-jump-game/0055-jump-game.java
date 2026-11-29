class Solution {
    public boolean canJump(int[] nums) {
        if(nums.length <= 1) return true;
        // int maxReach = 0 ;
        // for(int i = 0 ; i < nums.length ; i++){
        //     if(i > maxReach) return false;
        //     maxReach = Math.max(maxReach, i+nums[i]);
        //     if(maxReach >= nums.length - 1) return true;
        // }
        // return false;
        int n = nums.length;
        int goal = n - 1;
        for(int i = n - 1; i >= 0 ; i--){
            int max_jump = nums[i];
            if(i+max_jump >= goal){
                goal = i;
            }
        }
        if(goal == 0) return true;
        else return false;
    }
}