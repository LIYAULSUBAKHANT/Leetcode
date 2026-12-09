class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> s = new HashSet<>();

        for(int num : nums1)
        {
            s.add(num);
        }

        Set<Integer> resultSet = new HashSet<>();

        for(int num : nums2)
        {
            if(s.contains(num))
            {
                resultSet.add(num);
            }
        }

        int [] answer = new int [resultSet.size()];

        int index = 0;
        for (int num : resultSet)
        {
            answer[index++] = num;
        }

        return answer;
    }
}