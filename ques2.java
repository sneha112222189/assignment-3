import java.util.*;

class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> result = new ArrayList<>();
        backtrack(result, new ArrayList<>(), s, 0);
        return result;
    }

    // Recursive function to generate all palindrome partitions
    private void backtrack(List<List<String>> result, List<String> current, String s, int start) {
        // Base case: if we've reached the end of the string
        if (start == s.length()) {
            result.add(new ArrayList<>(current));
            return;
        }

        // Try all possible partitions starting at 'start'
        for (int end = start; end < s.length(); end++) {
            // If the substring s[start...end] is a palindrome
            if (isPalindrome(s, start, end)) {
                // Choose substring
                current.add(s.substring(start, end + 1));
                // Recurse for remaining string
                backtrack(result, current, s, end + 1);
                // Backtrack (undo last choice)
                current.remove(current.size() - 1);
            }
        }
    }

    // Helper function to check if substring s[left...right] is palindrome
    private boolean isPalindrome(String s, int left, int right) {
        while (left < right) {
            if (s.charAt(left) != s.charAt(right))
                return false;
            left++;
            right--;
        }
        return true;
    }
}
