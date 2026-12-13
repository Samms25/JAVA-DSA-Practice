import java.util.*;

public class StackAndQueueProblems {

    // Valid Parentheses using Stack - O(n) time, O(n) space
    public static boolean isValidBrackets(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (c == '(') stack.push(')');
            else if (c == '{') stack.push('}');
            else if (c == '[') stack.push(']');
            else if (stack.isEmpty() || stack.pop() != c) return false;
        }
        return stack.isEmpty();
    }

    // First Non-Repeating Character in a Stream using Queue
    public static String firstNonRepeating(String stream) {
        int[] freq = new int[26];
        Queue<Character> queue = new LinkedList<>();
        StringBuilder result = new StringBuilder();

        for (char ch : stream.toCharArray()) {
            freq[ch - 'a']++;
            queue.offer(ch);
            while (!queue.isEmpty() && freq[queue.peek() - 'a'] > 1) {
                queue.poll();
            }
            result.append(queue.isEmpty() ? '#' : queue.peek());
        }
        return result.toString();
    }

    public static void main(String[] args) {
        System.out.println("Valid Brackets ({[]}): " + isValidBrackets("{[]}"));
        System.out.println("Stream Output (aabcc): " + firstNonRepeating("aabcc"));
    }
}
