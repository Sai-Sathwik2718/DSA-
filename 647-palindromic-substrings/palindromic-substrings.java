class Solution {
    public int countSubstrings(String s) {
        int n=s.length();
        // int start=0,end=0;
        int cnt=0;
        for(int i=0;i<n;i++){
            cnt+=expand(s,i,i);
            cnt+=expand(s,i,i+1);
        }
        return cnt;
    }
    public static int expand(String s,int left,int right){
        int cnt=0;
        while(left>=0 && right<s.length() && s.charAt(left)==s.charAt(right)){
            cnt++;
            left--;
            right++;
        }
        return cnt;
    }
}