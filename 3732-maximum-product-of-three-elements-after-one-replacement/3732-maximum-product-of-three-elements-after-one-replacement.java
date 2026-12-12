
class Solution {
    public long maxProduct(int[] nums) {
        long f=0;
        long s=0;
        for(int n:nums){
            int val=Math.abs(n);
            if(val>=f){
                s=f;
                f=val;
            }
            else if(val>s){
                s=val;
            }
        }
        return 100000L*f*s;
    }
}
