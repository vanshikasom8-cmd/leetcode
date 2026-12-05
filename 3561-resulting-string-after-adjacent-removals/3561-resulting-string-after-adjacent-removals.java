
import java.util.*;

class Solution {
    public String resultingString(String s) {

        // Stack banaya characters store karne ke liye
        Stack<Character> st = new Stack<>();

        // String ke har character ko check karenge
        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            // Agar stack empty hai, character push kar do
            if (st.isEmpty()) {
                st.push(ch);
            } 
            else {

                // Stack ke top character ko nikalo (check karne ke liye)
                char top = st.peek();

                // Check karo ki dono characters consecutive hain ya nahi
                if (Math.abs(top - ch) == 1 || Math.abs(top - ch) == 25) {

                    // Consecutive hain toh purana character remove kar do
                    st.pop();

                    // Current character bhi add nahi karna
                } 
                else {

                    // Consecutive nahi hain toh current character push karo
                    st.push(ch);
                }
            }
        }

        // Stack ke characters se final answer banao
        StringBuilder ans = new StringBuilder();

        for (char ch : st) {
            ans.append(ch);
        }

        return ans.toString();
    }
}
