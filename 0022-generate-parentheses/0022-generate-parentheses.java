import java.util.*;

class Solution {
    void gen(int open, int close, int n, String s, List<String> list) {
        // A complete valid combination
        if (open == n && close == n) {
            list.add(s);
            return;
        }

        // We can add an opening parenthesis
        if (open < n) {
            gen(open + 1, close, n, s + "(", list);
        }

        // We can add a closing parenthesis only if it won't become invalid
        if (close < open) {
            gen(open, close + 1, n, s + ")", list);
        }
    }

    public List<String> generateParenthesis(int n) {
        List<String> list = new ArrayList<>();
        gen(0, 0, n, "", list);
        return list;
    }
}