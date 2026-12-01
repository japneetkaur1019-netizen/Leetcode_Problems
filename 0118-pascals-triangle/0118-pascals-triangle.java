class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> ans=new ArrayList<>();
        for(int i=0;i<numRows;i++){
            ans.add(generateRow(i));
        }
        return ans;
    }
    public List<Integer> generateRow(int row){
        List<Integer> list=new ArrayList<>();
        long val=1;
        list.add(1);

        for(int j=0;j<row;j++){
            val=val*(row-j);
            val=val/(j+1);
            list.add((int)val);
        }
        return list;
    }
}