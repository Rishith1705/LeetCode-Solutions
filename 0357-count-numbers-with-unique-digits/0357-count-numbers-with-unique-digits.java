class Solution {
    public int countNumbersWithUniqueDigits(int n) {
        int arr[]={1, 10, 91, 739, 5275, 32491, 168571, 712891, 2345851};
        return arr[n];
        // if (n == 0) return 1;
        // int res = 10;
        // int uniqueDigits = 9; 
        // int available = 9; 
        // for (int i = 2; i <= n && available > 0; i++) {
        //     uniqueDigits *= available;
        //     res += uniqueDigits;
        //     available--;
        // }
        // return res;
    }
}