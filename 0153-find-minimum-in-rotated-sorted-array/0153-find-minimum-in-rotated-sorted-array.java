class Solution {
    public int findMin(int[] nums) {
        int n=0;
        int r=nums.length-1;
        while(n<r){
            int mid=n+(r-n)/2;
            if(nums[mid]<nums[r]){
                r=mid;
            }
            else{
                n=mid+1;
            }
        }
        return nums[n];
    }
}