class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        return atmost(nums,goal)-atmost(nums,goal-1);
    }
    public int atmost(int[] nums,int goal){
        int head=0,tail=0;
        int sum=0,res=0;
        for(head=0;head<nums.length;head++){
            sum+=nums[head];
            while(sum>goal && tail<=head){
                sum-=nums[tail];
                tail++;
            }
            res+=head-tail+1;
        }
        return res;
    }
}