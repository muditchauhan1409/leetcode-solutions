class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> triangle = new ArrayList<>();
        for(int rowindex =  0; rowindex < numRows; rowindex++){
            List<Integer> row = new ArrayList<>();
            for(int col = 0; col <= rowindex; col++){
                if(col == 0 || col == rowindex){
                    row.add(1);
                }else{
                    List<Integer> previousrow = triangle.get(rowindex - 1);
                    row.add(previousrow.get(col -1) + previousrow.get(col));
                }
            }
            triangle.add(row);
        }
        return triangle;


        
    }
}