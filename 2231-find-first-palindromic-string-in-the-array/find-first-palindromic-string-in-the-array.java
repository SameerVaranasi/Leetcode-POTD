class Solution {
    private boolean isPalindrome(String l) {
        String reversed = new StringBuilder(l).reverse().toString();
        return l.equals(reversed);
    }

    public String firstPalindrome(String[] words) {
        for (int i = 0; i < words.length; i++) {
            if (isPalindrome(words[i])) {
                return words[i];
            }
        }
        return "";
    }
}