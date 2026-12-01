class Solution {
    public int minimumSum(int num) {
        int a =num/1000;
        int b=(num/100)%10;
        int c=(num/10)%10;
        int d=num%10;
        int arr[]={a,b,c,d};
        for(int i=0; i<4; i++){
            for(int j=i+1; j<4; j++){
                if(arr[i]>arr[j]){
                    int temp=arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
            }
        }
        int num1=arr[0]*10+arr[2];
        int num2=arr[1]*10+arr[3];

        return num1+num2;

    }
}