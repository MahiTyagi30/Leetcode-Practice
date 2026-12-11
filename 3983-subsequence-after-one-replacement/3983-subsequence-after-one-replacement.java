class Solution {
    public boolean canMakeSubsequence(String s, String t) {
       int n=s.length();
       int m=t.length();
         if (n > m) return false;

       int pre[]=new int[n];
       int j=0;
       for(int i=0;i<n;i++){
        while(j < m && s.charAt(i)!=t.charAt(j)){
            j++;
        }
        if(j==m){
            pre[i]=m;
        }
        else{
            pre[i]=j;
             j++;
        }
       
       }
       int[] suf=new int[n];
      j = m - 1;

       for(int i=n-1;i>=0;i--){
        while(j>=0&&s.charAt(i)!=t.charAt(j)){
            j--;
        }
        if(j<0){
suf[i]=-1;
        }
        else{
            suf[i]=j;
            j--;
        }
       }
       for(int i=0;i<n;i++){
        int l=(i==0) ? -1: pre[i-1];
        int r= (i == n-1)? m: suf[i+1];
        if(r - l > 1){
            return true;
        }
       }
         return false;
    }
}