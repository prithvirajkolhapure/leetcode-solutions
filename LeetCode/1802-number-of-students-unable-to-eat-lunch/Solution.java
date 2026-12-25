class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        int[] count = new int[2];

        for (int x : students) {
            count[x]++;
        }

        for (int x : sandwiches) {
            if (count[x] == 0)
                break;

            count[x]--;
        }

        return count[0] + count[1];
    }
}

// 1. Create a frequency array of size 2.
// 2. Count students according to their sandwich preferences.
// 3. Traverse the sandwiches array from the beginning.
// 4. If count[x] == 0, break the loop.
// 5. Otherwise, decrement count[x].
// 6. Return count[0] + count[1].