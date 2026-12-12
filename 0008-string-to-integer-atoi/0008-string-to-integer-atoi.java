class Solution {
    public int myAtoi(String s) {
       int i=0;
       int n=s.length();
       while(i<n && s.charAt(i)==' '){
        i++;
       }
       int sing=1;
       if(i<n && s.charAt(i)=='-'){
        sing=-1;
        i++;
       }else if(i<n && s.charAt(i)=='+'){
        i++;
       }
       long num=0;
       while(i<n && s.charAt(i)>='0' && s.charAt(i)<='9'){
            int digit=s.charAt(i)-'0';
            num=num*10+digit;
            if(sing*num>=Integer.MAX_VALUE){
                return Integer.MAX_VALUE;
            }
               if(sing*num<=Integer.MIN_VALUE){
                return Integer.MIN_VALUE;
            }
               i++;
       }
       return (int) (sing*num);
    }
}