class Solution {
    public int minOperations(int[] nums, int k) {
        int ans=0,sum=0;
        for(int i=0; i<nums.length; i++){
            sum+=nums[i];
        }
        ans=sum%k;
        return ans;
    }
}