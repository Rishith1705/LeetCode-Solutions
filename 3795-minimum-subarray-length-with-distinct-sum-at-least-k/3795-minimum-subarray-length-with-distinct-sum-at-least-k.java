class Solution {
    public int minLength(int[] nums, int k) {
        Map<Integer,Integer> freq=new HashMap<>();
        int left=0;
        long dis=0;
        int ans=Integer.MAX_VALUE;
        for(int right=0;right<nums.length;right++){
            int val=nums[right];
            freq.put(val,freq.getOrDefault(val,0)+1);
            if(freq.get(val)==1){
                dis+=val;
            }
            while(dis>=k){
                ans=Math.min(ans,right-left+1);
                int leftval=nums[left];
                freq.put(leftval,freq.get(leftval)-1);
                if(freq.get(leftval)==0){
                    dis-=leftval;
                }
                left++;
            }
        }
        return ans==Integer.MAX_VALUE ? -1:ans;
    }
}