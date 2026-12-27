
class Solution {
    public int findMaxLength(int[] nums) {

        HashMap<Integer, Integer> map = new HashMap<>();

        int sum = 0;
        int maxLength = 0;

        // Initially store prefix sum 0 at index -1
        map.put(0, -1);

        for (int i = 0; i < nums.length; i++) {

            // Convert 0 into -1
            if (nums[i] == 0) {
                sum--;
            } else {
                sum++;
            }

            // Check whether prefix sum already exists
            if (map.containsKey(sum)) {

                int oldIndex = map.get(sum);

                int length = i - oldIndex;

                maxLength = Math.max(maxLength, length);

            } else {

                // Store only the first occurrence
                map.put(sum, i);
            }
        }

        return maxLength;
    }
}
