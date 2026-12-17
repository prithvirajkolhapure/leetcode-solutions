class Solution {
    public boolean isSubsequence(String s, String t) {
        int i = 0, j = 0;

        while (i < s.length() && j < t.length()) {

            if (s.charAt(i) == t.charAt(j)) 
                i++;
            
            j++;
        }

        return i == s.length();
    }
}

// Use two pointers to traverse both strings:
// - i points to characters in s.
// - j points to characters in t.
// Whenever both characters match, move the pointer of s forward
// Always move the pointer of t forward because we must continue searching for the required characters.