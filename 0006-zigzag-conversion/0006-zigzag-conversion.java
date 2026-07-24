class Solution {
    public String convert(String s, int num) {
        if (num == 1) return s;
        StringBuilder a = new StringBuilder();
        for (int i = 0; i < num; i++) {
            for (int j = i; j < s.length(); j += (2 * (num - 1))) {
                a.append(s.charAt(j));
                if (i > 0 && i < num - 1 && j + (2 * (num - 1)) - (2 * i) < s.length()) {
                    a.append(s.charAt(j + (2 * (num - 1)) - (2 * i)));
                }
            }
        }
        return a.toString();
    }
}