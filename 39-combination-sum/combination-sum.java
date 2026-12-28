class Solution {
    private void findCombinations(int index, int[] arr, int target, List<List<Integer>> answer, List<Integer> list )
    {
        if(index == arr.length)
        {
            if(target == 0)
            {
                answer.add(new ArrayList<>(list));
            }
            return ;
        }

        if(arr[index] <= target)
        {
            list.add(arr[index]);

            findCombinations(index, arr, target - arr[index], answer, list);
            //remove
            list.remove(list.size() - 1);

        }

        findCombinations(index + 1, arr, target, answer, list);

    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> answer = new ArrayList<>();
        findCombinations(0, candidates, target, answer, new ArrayList<>());
        return answer;
    }
}