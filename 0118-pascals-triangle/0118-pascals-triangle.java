class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>>list=new ArrayList<>();
        for(int i=0; i<numRows; i++){
            ArrayList<Integer>k=new ArrayList<>(Collections.nCopies(i+1,1));
            for(int j=1; j<i; j++){
                int ans=list.get(i-1).get(j-1)+list.get(i-1).get(j);
                k.set(j,ans);
            }
            list.add(k);

            
        }
        return list;
    }
}