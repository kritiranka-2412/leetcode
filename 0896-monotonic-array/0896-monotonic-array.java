class Solution {
    public boolean isMonotonic(int[] nums) {
        boolean inc = true;
        boolean dec = true;
        for(int i=0;i<nums.length-1;i++){
            if(nums[i]>nums[i+1])
                inc = false;
        }
        for(int i=1;i<nums.length;i++){
            if(nums[i-1]<nums[i])
                dec = false;
        }
        if(dec || inc)
            return true;
        return false;
    }
}