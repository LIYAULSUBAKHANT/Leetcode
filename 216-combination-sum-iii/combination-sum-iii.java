class Solution {
    private void findCombination(int index, int k, int target, List<List<Integer>> answer, List<Integer> list)
    {
        if(list.size() == k)
        {
            if(target == 0)
            answer.add(new ArrayList<>(list));  

            return;
        }

            for(int i = index; i <= 9; i++)
            {
                // if(i > index && arr[i-1] == arr[i]) continue;
                // if(arr[i] > target) break;
                //add
                list.add(i);
                findCombination(i+1, k, target - i, answer, list);
                //remove
                list.remove(list.size() - 1);
            }
    }
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> answer = new ArrayList<>();
        findCombination(1, k, n, answer, new ArrayList<>());
        return answer;
    }
}