class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = words.length;
        String x = "";
        for (int i = 0; i < n; i++) {
            x += words[i];
            if (x.length() >= s.length()) {
                return s.equals(x);
            }
        }
        return false;
    }
}
