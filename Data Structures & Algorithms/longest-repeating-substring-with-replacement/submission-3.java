class Solution {
    public int characterReplacement(String s, int k) {
        Map<Character, Integer> window = new HashMap<>();

        int left = 0;
        int out = 0;
        int maxCount = 0;

        for (int i = 0; i < s.length(); i++) {
            if (window.containsKey(s.charAt(i))) {
                window.put(s.charAt(i), window.getOrDefault(s.charAt(i), 0) + 1);
            } else {
                window.put(s.charAt(i), 1);
            }

            maxCount = Math.max(maxCount, window.get(s.charAt(i)));

            while ((i - left + 1) - maxCount > k) {
                char l = s.charAt(left);
                window.put(l, window.get(l) - 1);
                left++;
            }

            out = Math.max(out, i - left + 1);
        }
        return out;
    }
}
