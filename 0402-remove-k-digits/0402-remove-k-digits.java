class Solution {
    public String removeKdigits(String num, int k) {
        StringBuilder stack = new StringBuilder();
        for (char digit : num.toCharArray()) {//traverse 
            while (k > 0 &&
                   stack.length() > 0 && stack.charAt(stack.length() - 1) > digit){//removes the larger element by comparing the privous digit
                stack.deleteCharAt(stack.length() - 1);
                k--;
            }
            stack.append(digit);
        }
        while (k > 0 && stack.length() > 0){            //Removes the digit 
            stack.deleteCharAt(stack.length() - 1);
            k--;
        }
        while (stack.length() > 1 &&
               stack.charAt(0) == '0') {

            stack.deleteCharAt(0);
        }
        if (stack.length() == 0) {
            return "0";
        }
        return stack.toString();
    }
}