class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> row=new ArrayList<>();
        for(int i=0;i<rowIndex+1;i++){
            if(i==0){
                row.add(1);
            }
            else{
                
                for(int j=row.size()-1;j>=1;j--){
                    row.set(j, row.get(j - 1) + row.get(j));
                }
                row.add(1);
            }
        }
        return row;
    }
}code tantra
