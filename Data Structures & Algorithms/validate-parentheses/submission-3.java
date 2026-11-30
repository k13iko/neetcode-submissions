class Solution {
    public boolean isValid(String s) {
        Map<Character, Character> chars = new HashMap<>();
        chars.put('(', ')');
        chars.put('{', '}');
        chars.put('[', ']');

        Stack<Character> stack = new Stack<>();
        
        for (char c : s.toCharArray()) {
            if (chars.containsKey(c)) {
                stack.push(c);
            } else {
                if (!stack.isEmpty() && chars.get(stack.peek()) == c) {
                    stack.pop();
                } else {
                    return false;
                }
            }
        }

        if (stack.isEmpty()) {
            return true;
        } else {
            return false;
        }
    }
}
