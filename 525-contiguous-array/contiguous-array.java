class Solution {
    public int findMaxLength(int[] nums) {
        
        Map <Integer, Integer > map = new HashMap<>();

        map.put(0,-1);

        int prefixSum = 0;
        int maxLen = 0;
        for(int i = 0; i < nums.length; i++)
        {
            if(nums[i] == 0) prefixSum -- ;
            else prefixSum++;

            if(map.containsKey(prefixSum))
            {
                int len = i - map.get(prefixSum);
                maxLen = Math.max(len, maxLen);
            }

            else{
                map.put(prefixSum, i);
            }
            
        }

        return maxLen;
    }
}