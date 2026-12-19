import java.util.Deque;
import java.util.LinkedList;

class Solution {
    public boolean isValid(String s) {
        Deque<Character> queue = new LinkedList<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(' || c == '[' || c == '{') {
                queue.addLast(c);
            }
            else {
                if (queue.isEmpty()) {
                    return false;
                }
                char last = queue.pollLast();
                if ((c == ')' && last != '(') ||
                    (c == ']' && last != '[') ||
                    (c == '}' && last != '{')) {
                    return false;
                }
            } 
        }
        return queue.isEmpty();
    }
}
