class Solution {
    private int gcdfind(int a,int b){
        while(b!=0){
            int t=a%b;
            a=b;
            b=t;
        }
        return a;
    }
    public long gcdSum(int[] nums) {
        int n=nums.length;
        int[] pre=new int[n];
        int max=0;
        for(int i=0;i<n;i++){
            max=Math.max(max,nums[i]);
            pre[i]=gcdfind(nums[i],max);
        }
        Arrays.sort(pre);
        long sum=0;
        int low=0,high=n-1;
        while(low<high){
            sum+=gcdfind(pre[low],pre[high]);
            low++;
            high--;
        }
        return sum;
    }
}