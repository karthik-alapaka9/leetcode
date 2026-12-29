class Solution {
    public List<String> summaryRanges(int[] nums) {
        ArrayList<String>ans=new ArrayList<>();
        int start=0;
        for(int i=1; i<=nums.length; i++){
            if(i==nums.length || (long) nums[i]!=(long)nums[i-1]+1){
                if(start==i-1){
                    ans.add(String.valueOf(nums[start]));
                }else{
                    ans.add(nums[start]+"->"+nums[i-1]);
                }
                start=i;
            }
            
        } 
        return ans;
    }
}