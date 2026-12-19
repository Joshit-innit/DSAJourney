class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String fullword = "";
        for (String word : words) {
            fullword = fullword + word;
            if (fullword.equals(s)) {
                return true;
            }
            if (fullword.length() > s.length()) {
                return false;
            } 
        }
        return false;
    }
}