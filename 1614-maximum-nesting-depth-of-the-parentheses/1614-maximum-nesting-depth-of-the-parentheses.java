class Solution {
    public int maxDepth(String s) {
        int b=0;
        int ans=0;
        for(char ch:s.toCharArray()){
            if(ch=='(')b++;
            else if(ch==')')b--;
            ans=Math.max(ans,b);
        }
        return ans;
    }
}