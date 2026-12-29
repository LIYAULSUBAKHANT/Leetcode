class Solution {
    private void findSubsets(int index, int[] arr, List<List<Integer>> answer, List<Integer> list)
    {
        answer.add(new ArrayList<>(list));

        for(int i = index; i < arr.length; i++)
        {
            if(i > index && arr[i-1] == arr[i]) continue;
            //add
            list.add(arr[i]);
            findSubsets(i + 1, arr, answer, list);
            //remove
            list.remove(list.size() - 1);   
        }
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        
        List<List<Integer>> answer = new ArrayList<>();
        Arrays.sort(nums);
        findSubsets(0, nums, answer, new ArrayList<>());
        return answer;
    }
}