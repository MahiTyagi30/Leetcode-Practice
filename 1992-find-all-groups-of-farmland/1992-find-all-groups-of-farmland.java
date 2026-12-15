class Solution {
    public int[][] findFarmland(int[][] land) {
        int m=land.length;
        int n=land[0].length;
        boolean[][] vis=new boolean[m][n];
        List<int[]> ans=new ArrayList<>();
        int dr[]={-1,1,0,0};
        int dc[]={0,0,-1,1};
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(land[i][j]==1&&vis[i][j]==false){
                    int r1=i;
                    int c1=j;
                     int maxRow = i;
                    int maxCol = j;
                    Queue<int[]> q=new LinkedList<>();
                    q.add(new int[]{i,j});
                    vis[i][j]=true;
                    while(!q.isEmpty()){
                        int[] curr=q.poll();
                        int r=curr[0];
                        int c=curr[1];
                         maxRow = Math.max(maxRow, r);
                        maxCol = Math.max(maxCol, c);
                        for(int k=0;k<4;k++){
                            int nr=dr[k]+r;
                            int nc=dc[k]+c;
                            if(nr>=0&&nr<m&&nc>=0&&nc<n&&land[nr][nc]==1&&vis[nr][nc]==false){
                                vis[nr][nc]=true;
                                 q.offer(new int[]{nr, nc});
                            }
                        }
                    }
                    ans.add(new int[]{
                        r1, c1, maxRow, maxCol});
                }
                
            }
        }
       return ans.toArray(new int[ans.size()][]);
    }
}