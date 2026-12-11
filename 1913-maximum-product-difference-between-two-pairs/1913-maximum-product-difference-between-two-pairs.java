class Solution {
    
    public int maxProductDifference(int[] nums) {
        int max1=Integer.MIN_VALUE;
        int max2=Integer.MIN_VALUE;
        int min1=Integer.MAX_VALUE;
        int min2=Integer.MAX_VALUE;
        for(int num1 :nums){
            if(num1>max1){
                max2=max1;
                max1=num1;
            }else if(num1>max2){
                max2=num1;
            }
            if(num1<min1){
                min2=min1;
                min1=num1;
            }else if(num1<min2){
                min2=num1;
            }
        }
        return (max1*max2)-(min1*min2);
    

    }
}