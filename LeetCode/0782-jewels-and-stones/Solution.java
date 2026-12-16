class Solution {
    public int numJewelsInStones(String jewels, String stones) {

        int[] freq = new int[128];
        int count = 0;

        // Count all stones
        for (int i = 0; i < stones.length(); i++) {
            freq[stones.charAt(i)]++;
        }

        // Add frequencies of jewel types
        for (int i = 0; i < jewels.length(); i++) {
            count += freq[jewels.charAt(i)];
        }

        return count;
    }
}

// 1. Create an integer frequency array of size 128.
// 2. Traverse stones and increment each character's frequency.
// 3. Initialize count = 0.
// 4. Traverse jewels.
// 5. Add the frequency of each jewel character to count.
// 6. Return count.