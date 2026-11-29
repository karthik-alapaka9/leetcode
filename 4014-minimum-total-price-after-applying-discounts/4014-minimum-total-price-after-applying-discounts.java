class Solution {
    public double minPrice(int[] prices, int[] discounts) {
        Arrays.sort(prices);
        Arrays.sort(discounts);
        int a=prices.length-1;
        int b=discounts.length-1;
        double ans=0;
        while(a>=0 && b>=0){
            ans+=prices[a]*(100-discounts[b])/100.0;
            a--;
            b--;
        }
        while(a>=0){
            ans+=prices[a];
            a--;
        }
        return ans;


    }
}