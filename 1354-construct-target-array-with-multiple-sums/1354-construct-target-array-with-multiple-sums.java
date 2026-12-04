class Solution {
    public boolean isPossible(int[] target) { 

      
       PriorityQueue<Long>pq=new PriorityQueue<>(Collections.reverseOrder());
       long sum=0;
       for(long num: target){
        pq.offer((long)num);
        sum+=num;

       }
       while(true){
        long max=pq.poll();
        long rest=sum-max;
         if (rest == 1 || max==1) {
                return true;
            }
        if(rest==0 || max<=rest){
            return false;
        }
        long pre=max%rest;
        if(pre==0){
            return false;
        }
        sum = pre + rest;
        pq.offer(pre);
       }
    }
}