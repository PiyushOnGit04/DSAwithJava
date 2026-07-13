package Strings;

public class LongestCommonPrefix {
    public static void main(String[] args) {
        String [] strs = {"flower", "flow", "flight"};
        System.out.println(commonPrefix(strs));
    }
    public static StringBuilder commonPrefix(String[] strs) {
        StringBuilder ans = new StringBuilder();

        // Handle edge cases: null or empty array
        if (strs == null || strs.length == 0) {
            return ans;
        }

        // Loop through each character of the first string
        for (int i = 0; i < strs[0].length(); i++) {
            char ch = strs[0].charAt(i);

            // Check this character against the same position in all other strings
            for (int j = 1; j < strs.length; j++) {
                // If the current string is too short or the character doesn't match, we are done
                if (i >= strs[j].length() || strs[j].charAt(i) != ch) {
                    return ans;
                }
            }

            // If all strings matched at index i, add it to the prefix
            ans.append(ch);
        }

        return ans;
    }
}
