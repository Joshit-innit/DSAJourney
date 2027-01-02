class Solution {
    public int secondHighest(String s) {
        int highest = -1;
        int secondHighest = -1;
        for (char ch : s.toCharArray()) {
            if (Character.isDigit(ch)) {
                int digit = ch - '0';
                if (digit > highest) {
                    secondHighest = highest;
                    highest = digit;
                }else if (digit > secondHighest && digit < highest) {
                    secondHighest = digit;
                }
            }
        }
        return secondHighest;
    }
}