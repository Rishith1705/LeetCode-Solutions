class Solution {
    private static final int MOD = 1_000_000_007;
    public int sumSubarrayMins(int[] arr) {
        int n = arr.length;
        long[] left = new long[n];
        long[] right = new long[n];
        Stack<Integer> st=new Stack<>();
        for (int i=0;i<n;i++) {
            while(!st.isEmpty() && arr[st.peek()]>arr[i]) {
                st.pop();
            }
            left[i] = st.isEmpty() ? i + 1 : i - st.peek();
            st.push(i);
        }
        st.clear();
        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && arr[st.peek()] >= arr[i]) {
                st.pop();
            }
            right[i] = st.isEmpty() ? n - i : st.peek() - i;
            st.push(i);
        }
        long answer = 0;
        for (int i = 0; i < n; i++) {
            answer = (answer +
                    (long) arr[i] * left[i] % MOD * right[i]) % MOD;
        }
        return (int) answer;
    }
}