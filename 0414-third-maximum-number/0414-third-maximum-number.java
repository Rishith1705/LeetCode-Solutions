class Solution {
    public int thirdMax(int[] nums) {
        HashSet<Integer> arr= new HashSet<>();
        for(int x:nums){
            arr.add(x);
        }
        ArrayList<Integer> list=new ArrayList<>(arr);
        Collections.sort(list,Collections.reverseOrder());
        if(list.size()<3){
            return list.get(0);
        }
        return list.get(2);
    }
}