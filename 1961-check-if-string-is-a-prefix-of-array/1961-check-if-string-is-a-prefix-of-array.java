class Solution {
    public boolean isPrefixString(String s, String[] words) {
        List<String> list = new ArrayList<>();
        list.add(words[0]);
        for (int i = 1; i < words.length; i++) {
            StringBuilder sb = new StringBuilder(list.get(i - 1));
            sb.append(words[i]);
            list.add(sb.toString());
        }

        for (String sentence : list) {
            if (s.equals(sentence)) {
                return true;
            }
        }
        return false;
    }
}