class Solution {
    public long smallestNumber(long num) {
        if(num==0){
            return 0;
        }
        boolean negative=num<0;
       num=Math.abs(num);
       int count[]=new int [10];
       while(num>0){
        int digit= (int) (num%10);
        count[digit]++;
        num=num/10;
       }
       long ans=0;
       if(negative){
        for(int i=9; i>=0; i--){
            while(count[i]>0){
            ans=ans*10+i;
            count[i]--;
          }
        }
        return -ans;
       }
       for(int i=1; i<=9; i++){
          if(count[i]>0){
              ans=ans*10+i;
              count[i]--;
              break;
          }
       }
       for(int i=0; i<=9; i++){
           while(count[i]>0){
            ans=ans*10+i;
            count[i]--;
       }
       }
       return ans;
    }
}