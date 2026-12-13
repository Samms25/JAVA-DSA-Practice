import java.util.*;

public class SlidingWindowAndTwoPointers {

    // Maximum Sum Subarray of size K - O(n) time, O(1) space
    public static int maxSubarraySum(int[] arr, int k) {
        int windowSum = 0;
        for (int i = 0; i < k; i++) windowSum += arr[i];

        int maxSum = windowSum;
        for (int i = k; i < arr.length; i++) {
            windowSum += arr[i] - arr[i - k];
            maxSum = Math.max(maxSum, windowSum);
        }
        return maxSum;
    }

    // Longest Substring Without Repeating Characters - O(n) time, O(min(n, 26)) space
    public static int lengthOfLongestSubstring(String s) {
        Set<Character> set = new HashSet<>();
        int left = 0, maxLen = 0;
        for (int right = 0; right < s.length(); right++) {
            while (set.contains(s.charAt(right))) {
                set.remove(s.charAt(left++));
            }
            set.add(s.charAt(right));
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }

    public static void main(String[] args) {
        System.out.println("Max Subarray Sum (k=3): " + maxSubarraySum(new int[]{2, 1, 5, 1, 3, 2}, 3));
        System.out.println("Longest Unique Substring (abcabcbb): " + lengthOfLongestSubstring("abcabcbb"));
    }
}
