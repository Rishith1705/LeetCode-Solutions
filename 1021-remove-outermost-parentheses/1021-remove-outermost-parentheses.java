class Solution {
    public String removeOuterParentheses(String s) {
        StringBuilder res=new StringBuilder();
        int lel=0;
        for(char ch:s.toCharArray()){
            if(ch=='('){
                if(lel>0){
                    res.append(ch);
                }
                lel++;
            }else{
                lel--;
                if(lel>0){
                    res.append(ch);
                }
            }
        }
        return res.toString();
    }
}