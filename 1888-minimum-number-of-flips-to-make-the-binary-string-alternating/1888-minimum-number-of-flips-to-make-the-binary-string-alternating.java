class Solution {
    public int minFlips(String s) {
        int n=s.length();
        String ss=s+s; 
        int minFlips=n;
        char[] pattern1=new char[2*n]; 
        char[] pattern2=new char[2*n]; 
        for (int i=0;i<2*n;i++) {
            pattern1[i]=(i%2==0) ? '0' : '1';
            pattern2[i]=(i%2==0) ? '1' : '0';
        }
        int diff1=0,diff2=0;
        for (int  i=0;i<2*n;i++) {
            if (ss.charAt(i)!=pattern1[i]) diff1++;
            if (ss.charAt(i)!=pattern2[i]) diff2++;
            if (i >= n) {
                if (ss.charAt(i - n) != pattern1[i - n]) diff1--;
                if (ss.charAt(i - n) != pattern2[i - n]) diff2--;
            }
            if (i >= n - 1) {
                minFlips = Math.min(minFlips, Math.min(diff1, diff2));
            }
        }
        return minFlips;
    }
}