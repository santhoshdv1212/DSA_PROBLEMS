class Solution {
    public int[] getConcatenation(int[] nums) {
        int k=nums.length;
        int[] m=new int[k*2];
        for(int i=0;i<k;i++)
        {
            m[i]=nums[i];
            m[i+k]=nums[i];
        }
        return m;
    }
}