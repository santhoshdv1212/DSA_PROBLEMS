class Solution {
    public void moveZeroes(int[] nums) {
        int m=0;
        for(int num:nums)
        {
            if(num!=0) nums[m++]=num;
        }
        while(m<nums.length)
        {
            nums[m++]=0;
        }
        
    }
}