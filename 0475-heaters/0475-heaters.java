class Solution {
    public int findRadius(int[] houses, int[] heaters) {
        Arrays.sort(heaters);
        int answer=0;
        for (int house : houses){
             int index=Arrays.binarySearch(heaters,house);
        int nearst;
        if(index>=0){
            nearst=0;
        }else {
            int right=-index-1;
            int left=right-1;
            if(left<0){
                nearst=heaters[right]-house;
            }else if(right>=heaters.length){
                 nearst=house-heaters[left];
            }else{
                int leftdis=house-heaters[left];
                int rightdis=heaters[right]-house;
                nearst=Math.min(leftdis,rightdis);
            }
            
        }
        answer=Math.max(answer,nearst);
        }
        return answer;
    }
}