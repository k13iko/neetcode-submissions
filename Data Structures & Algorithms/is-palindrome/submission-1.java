class Solution {
    public boolean isPalindrome(String s) {
        StringBuilder forward = new StringBuilder();
        StringBuilder backward = new StringBuilder();
        char[] string = s.toCharArray();

        for (int i = 0; i < string.length; i++) {
            if (Character.isLetterOrDigit(string[i])) {
                forward.append(Character.toLowerCase(string[i]));
            }
        }

        for (int i = string.length - 1; i >= 0; i--) {
            if (Character.isLetterOrDigit(string[i])) {
                backward.append(Character.toLowerCase(string[i]));
            }
        }

        return forward.toString().equals(backward.toString());
    }
}
