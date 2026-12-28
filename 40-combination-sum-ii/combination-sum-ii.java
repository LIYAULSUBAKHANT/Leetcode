class Solution {
    private void findCombination(int index, int[] arr, int target, List<List<Integer>> answer, List<Integer> list)
    {
            if(target == 0)
            {
                answer.add(new ArrayList<>(list));
                return;
            }

            for(int i = index; i < arr.length; i++)
            {
                if(i > index && arr[i-1] == arr[i]) continue;
                if(arr[i] > target) break;
                //add
                list.add(arr[i]);
                findCombination(i+1, arr, target - arr[i], answer, list);
                //remove
                list.remove(list.size() - 1);
            }

    }
    

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> answer = new ArrayList<>();
        Arrays.sort(candidates);
        findCombination(0, candidates, target, answer, new ArrayList<>());
        return answer;
    }
}