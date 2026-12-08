class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long first=0;
        long tot=0;
        for(int i=0;i<n;i++){
            tot+=nums[i];
        }
        long mini=Integer.MAX_VALUE;
        int ans=0;
        for(int i=0;i<n;i++){
            first+=nums[i];
            long left=first/(i+1);
            long right=0;
            if(i!=n-1){
                right=(tot-first)/(n-i-1);
            }
            long avg=Math.abs(left-right);
            if(avg<mini){
                mini=avg;
                ans=i;
            }
        }
        return ans;
    }
}