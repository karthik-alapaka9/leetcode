class Solution {
    public int findNonMinOrMax(int[] nums) {
        int max=nums[0];
        int min=nums[0];
        for(int num:nums){
            max=Math.max(max,num);
            min=Math.min(min,num);
        }
        for(int num :nums){
            if(max!=num&& min!=num){
                return num;
            }
        }
        return -1;
    }
}