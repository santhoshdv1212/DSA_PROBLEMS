class Solution {
    public int[] runningSum(int[] nums) {
        int m=nums.length;
        int [] k=new int[m];
        int sum=0,i=0;
        for(i=0;i<m;i++)
        {
            sum+=nums[i];
            k[i]=sum;
        }return k;
    }
    
}