class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Map <Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++){
            
            int element = nums[i];

            if(map.containsKey(element))
            {
                int oldIndex = map.get(element);

                if(i - oldIndex <= k)
                {
                    return true;
                }

            }

            map.put(element, i);
        }

        return false;
    }
}