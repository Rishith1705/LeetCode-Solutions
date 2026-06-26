class Solution {
    public String reverseWords(String s) {
        s=s.trim();
        String[] words=s.split("\\s+");
        StringBuilder res=new StringBuilder();
        for(int i=words.length-1;i>=0;i--){
            //StringBuilder temp = new StringBuilder(words[i]);
            res.append(words[i]);
            if(i!=0){
                res.append(" ");
            }
        }
        return res.toString();
       
        /*s ="the sky is blue"
        Output:"eht yks si eulb"
       s=s.trim();
        String[] words=s.split("");
        StringBuilder res=new StringBuilder();
        for(int i=0;i<words.length;i++){
            StringBuilder temp = new StringBuilder(words[i]);
            res.append(temp.reverse());
            if(i!=words.length-1){
                res.append(" ");
            }
        }
        return res.toString();*/
    }
}