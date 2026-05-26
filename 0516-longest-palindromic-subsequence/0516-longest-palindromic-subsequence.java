class Solution {
    public int longestPalindromeSubseq(String s) {
        int n=s.length();
        int dp[][]=new int[n][n];
        for(int i=0;i<n;i++){
            dp[i][i]=1;
        }
        for(int i=2;i<=n;i++){
            for(int j=0;j<=n-i;j++){
                int len=i+j-1;
                if(s.charAt(j)==s.charAt(len)){
                    if(i==2){
                        dp[j][len]=2;
                    }else{
                        dp[j][len]=2+dp[j+1][len-1];
                    } 
                }else{
                    dp[j][len]=Math.max(dp[j][len-1],dp[j+1][len]);
                }
            }
        }
        return dp[0][n-1];
    }
}