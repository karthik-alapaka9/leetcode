class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer>list=new ArrayList<>();
        list.add(1);
        for(int i=1; i<=rowIndex; i++){
            List<Integer>set=new ArrayList<>();
            set.add(1);
            for(int j=1; j<i; j++){
                int ans=list.get(j-1)+list.get(j);
                set.add(ans);

            }
            set.add(1);
            list=set;
        }
        return list;
    }
}