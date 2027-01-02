
class Solution {
    // Check if s[left...right] is a palindrome.
    private boolean isPalindrome(String s, int left, int right) {
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    // Generate palindrome partitions from start.
    private void backtrack(
        int start,
        String s,
        List<String> current,
        List<List<String>> answer
    ) {
        // Reached the end, so store the partition.
        if (start == s.length()) {
            answer.add(new ArrayList<>(current));
            return;
        }

        // Try every possible substring.
        for (int end = start; end < s.length(); end++) {
            if (isPalindrome(s, start, end)) {

                // Choose the palindrome substring.
                current.add(s.substring(start, end + 1));

                // Explore the remaining string.
                backtrack(end + 1, s, current, answer);

                // Undo the choice for the next partition.
                current.remove(current.size() - 1);
            }
        }
    }

    // Return all palindrome partitions.
    public List<List<String>> partition(String s) {
        List<List<String>> answer = new ArrayList<>();
        List<String> current = new ArrayList<>();

        backtrack(0, s, current, answer);
        return answer;
    }
}

class Main {
    // Driver code.
    public static void main(String[] args) {
        String s = "aab";

        Solution solution = new Solution();
        List<List<String>> answer = solution.partition(s);

        System.out.println(answer);
    }
}