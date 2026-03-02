class Solution{
    public int minSwaps(int[][] grid){
        int n=grid.length;
        int[] rightmost=new int[n];
        for(int i=0;i<n;i++){
            int last=-1;
            for(int j=0;j<n;j++){
                if(grid[i][j]==1){
                    last=j;
                }
            }
            rightmost[i]=last;
        }
        int swaps=0;
        for(int i=0;i<n;i++){
            int j=i;
            while(j<n&&rightmost[j]>i){
                j++;
            }
            if(j==n){
                return -1;
            }
            while(j>i){
                int temp=rightmost[j];
                rightmost[j]=rightmost[j-1];
                rightmost[j-1]=temp;
                j--;
                swaps++;
            }
        }
        return swaps;
    }
}