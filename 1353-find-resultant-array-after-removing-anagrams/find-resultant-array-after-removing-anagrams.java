class Solution {
    public List<String> removeAnagrams(String[] words) {
        List<String> answer = new ArrayList<>();
        answer.add(words[0]);

        for(int i = 1; i < words.length; i++)
        {
            char[] prev = words[i-1].toCharArray();
            Arrays.sort(prev);

            char[] current = words[i].toCharArray();
            Arrays.sort(current);

            if(!Arrays.equals(prev,current)) answer.add(words[i]);
        }

        return answer;
    }
}