import java.util.Stack;

public class LongestValidParentheses {

    public static int findMaxLength(String s) {
        if (s == null || s.length() < 2) {
            return 0;
        }

        Stack<Integer> st = new Stack<>();
        st.push(-1);
        int maxLen = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            
            if (ch == '(') {
                st.push(i);
            } else {
                st.pop();
                if (st.isEmpty()) {
                    st.push(i);
                } else {
                    maxLen = Math.max(maxLen, i - st.peek());
                }
            }
        }

        return maxLen;
    }

    public static void main(String[] args) {
        String s1 = "(()";
        String s2 = ")()())";
        String s3 = "";

        System.out.println("Output 1: " + findMaxLength(s1));
        System.out.println("Output 2: " + findMaxLength(s2));
        System.out.println("Output 3: " + findMaxLength(s3));
    }
}
