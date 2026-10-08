class Solution {
    public List<List<Integer>> generate(int numRows) {
         List<List<Integer>> ans = new ArrayList<>();

        //optimized one as mai 1 har jagah q add kruu , i will add where it is necessary only and else me wo formula 
         for(int i = 0;i<numRows;i++){
            List<Integer> l = new ArrayList<>();
            for(int j = 0;j<=i;j++){
                if(j==0 || j==i) l.add(1);
                else{
                    l.add(ans.get(i-1).get(j-1) + ans.get(i-1).get(j));
                }
            }
            ans.add(l);
         }
        return ans;
    }
}