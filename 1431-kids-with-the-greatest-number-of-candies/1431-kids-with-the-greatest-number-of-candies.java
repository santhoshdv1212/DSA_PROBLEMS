class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int m=candies.length;
        int max=0;
        for(int num:candies)
        {
            if(num>max) max=num;
        }
        List<Boolean> a=new ArrayList<>() ;
        for(int i=0;i<m;i++)
        {
            if(candies[i]+extraCandies >=max)
            {
                a.add(true);
            }
            else{
                a.add(false);
            }
        }
        return a;
    }
}