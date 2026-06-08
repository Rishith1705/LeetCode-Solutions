class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int curr=0;
        for (int i=0;i<k;i++) {
            curr+=cardPoints[i];
        }
        int ans=curr;
        int n=cardPoints.length;
        for (int left=k - 1,right=n - 1;left>=0;left--,right--) {
            curr -=cardPoints[left];
            curr +=cardPoints[right];
            ans= Math.max(ans, curr);
        }
        return ans;
    }
}