class Solution {
    public int countMajoritySubarrays(int[] nums, int target) {
        int n = nums.length;
        int balance = n + 1;
        int[] freq = new int[2 * n + 2];
        int[] pref = new int[2 * n + 2];
        freq[balance] = 1;
        pref[balance] = 1;
        int ans = 0;
        for (int num : nums) {
            if (num == target) {
                balance++;
            } else {
                balance--;
            }
            freq[balance]++;
            pref[balance] = pref[balance - 1] + freq[balance];
            ans += pref[balance - 1];
        }
        return ans;
    }
}