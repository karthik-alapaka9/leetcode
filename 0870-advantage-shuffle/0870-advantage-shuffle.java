class Solution {
    public int[] advantageCount(int[] nums1, int[] nums2) {
        int n=nums1.length;
        Arrays.sort(nums1);
        Integer  indice[]=new Integer  [n];
        for(int i=0; i<nums1.length; i++){
            indice[i]=i;
        }
        
        Arrays.sort(indice, (a,b) ->
       Integer.compare(nums2[a], nums2[b]));
         

        int result []=new int [n];
        int left=0;
        int right=n-1;
        for(int i=n-1; i>=0; i--){
            int index = indice[i];
            int target = nums2[index];
            if(nums1[right]>target){
                result[index] = nums1[right];
                right--;
            }else{
                 result[index] = nums1[left];
                 left++;
            }
        }
        

        return result;
    }
}