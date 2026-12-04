class Solution {
    public int maximum69Number (int num) {
        int index = 0;
        int temp = num;
        int i = 0;
        while (num > 0) {
            i++;
            int lastDigit = num % 10;
            if (lastDigit == 6) {
                index = i;
            }
            num /= 10;
        }
        if (index == 0) {
            return temp;
        }

        return temp + 3 * (int)Math.pow(10, index - 1);

    }
}