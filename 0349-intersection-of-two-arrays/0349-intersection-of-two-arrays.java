class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        int hash[]= new int [1001];
        ArrayList<Integer>list = new ArrayList<>();
        for (int i : nums1){
           hash[i]++;
        }
        for(int i: nums2){
            if(hash[i]>0){
                list.add(i);
                hash[i]=0;
            }
        }
        int r =0;
        int res[]= new int [list.size()];
        for(int x:list){
            res[r++]=x;
        }
        return res;
    }
}