
import java.util.*;

class Solution {

    public List<String> letterCombinations(String digits) {

        List<String> result = new ArrayList<>();

        if (digits.length() == 0) {
            return result;
        }

        String[] phone = {
            "", "", "abc", "def", "ghi",
            "jkl", "mno", "pqrs", "tuv", "wxyz"
        };

        backtrack(0, digits, "", phone, result);

        return result;
    }

    public void backtrack(int index, String digits,
                          String current, String[] phone,
                          List<String> result) {

        if (index == digits.length()) {
            result.add(current);
            return;
        }

        String letters = phone[digits.charAt(index) - '0'];

        for (int i = 0; i < letters.length(); i++) {

            char ch = letters.charAt(i);

            backtrack(index + 1, digits,
                      current + ch, phone, result);
        }
    }
}
