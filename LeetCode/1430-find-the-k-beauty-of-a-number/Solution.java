class Solution {
    public int divisorSubstrings(int num, int k) {
        String s = String.valueOf(num);
        int count = 0;

        for (int i = 0; i <= s.length() - k; i++) {
            int x = Integer.parseInt(s.substring(i, i + k));

            if (x != 0 && num % x == 0)
                count++;
        }

        return count;
    }
}

// 1. Convert the integer into a string.
// 2. Initialize count = 0.
// 3. Traverse the string using a window of size k.
// 4. Extract the substring of length k.
// 5. Convert the substring into an integer.
// 6. If the integer is nonzero and divides num completely, increment count.
// 7. Return count.