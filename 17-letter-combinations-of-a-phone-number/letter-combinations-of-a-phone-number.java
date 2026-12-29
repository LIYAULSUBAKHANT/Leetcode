class Solution {
    private void phoneNumber(int index, String digits, StringBuilder current, List<String> answer, String[] mapping )
    {
        if(index == digits.length())
        {
            answer.add(current.toString());
            return;
        }
        //Get coressponding letters
        String letters = mapping[digits.charAt(index) - '0'];

        for(int i = 0; i < letters.length(); i++)
        {
            //choose
            current.append(letters.charAt(i));
            //explore
            phoneNumber(index + 1, digits, current, answer, mapping);
            //remove
            current.deleteCharAt(current.length() - 1);
        }
    }
    public List<String> letterCombinations(String digits) {
        List<String> answer = new ArrayList<>();
        StringBuilder current = new StringBuilder();

        if(digits.length() == 0) return answer;

        String[] mapping = {
            "", "", "abc", "def",
            "ghi", "jkl", "mno",
            "pqrs", "tuv", "wxyz"
        };

        phoneNumber(0, digits, current, answer, mapping);
        return answer;
    }
}