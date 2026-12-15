class Solution {
    public int[][] findFarmland(int[][] land) {
        int n = land.length;
        int m = land[0].length;
        List<int[]> ans = new ArrayList<>();
        for(int i = 0; i < n; i++){
            for(int j = 0; j< m; j++){
                if(land[i][j] == 1 && (i == 0 || land[i-1][j] == 0) && (j == 0 || land[i][j-1] == 0)){
                    int b = i;
                    int r = j;
                    while(b + 1 < n && land[b+1][j] == 1)
                        b++;
                    while(r + 1 < m && land[i][r+1] == 1)
                        r++;
                    ans.add(new int[]{i,j,b,r});
                }
            }
        }
        return ans.toArray(new int[ans.size()][]);
    }
}