class Solution {
    public int maxPower(String s) {

        int count = 1;
        int max = 1;

        for (int i = 1; i < s.length(); i++) {

            if (s.charAt(i) == s.charAt(i - 1)) {
                count++;
            } else {
                count = 1;
            }

            max = Math.max(max, count);
        }

        return max;
    }
}

// 2. nitialize count = 1 and max = 1.
// 3. Traverse the string from index 1.
// 4. Compare the current character with the previous character.
// 5. If both characters are equal, increment count.
// 6. Otherwise, reset count = 1.
// 7. Update max = Math.max(max, count).
// 8. Repeat until the end of the string.
// 9. Return max.