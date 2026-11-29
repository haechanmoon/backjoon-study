class Solution {
    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (int i = 0; i < s.length(); i++) {
            char a = s.charAt(i);
            if (a == '(' || a == '{' || a == '[') {
                stack.push(a);
            } else if (a == ']') {
                if (stack.isEmpty()) return false;
                if (stack.pop() != '[') return false;
            } else if (a == '}') {
                if (stack.isEmpty()) return false;
                if (stack.pop() != '{') return false;
            } else if (a == ')') {
                if (stack.isEmpty()) return false;
                if (stack.pop() != '(') return false;
            }
        }
        return stack.isEmpty();
    }
}