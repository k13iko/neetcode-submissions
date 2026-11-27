class Solution {
    public boolean isAnagram(String s, String t) {
        char[] charS = s.toCharArray();
        char[] charT = t.toCharArray();

        Arrays.sort(charS);
        Arrays.sort(charT);

        if (charS.length == charT.length) {
            for (int i = 0; i < charS.length; i++) {
                if (charS[i] != charT[i]) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }
}
