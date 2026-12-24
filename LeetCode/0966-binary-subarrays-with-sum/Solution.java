class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        return atMost(nums, goal) - atMost(nums, goal - 1);
    }

    private int atMost(int[] nums, int goal) {
        if (goal < 0) return 0;

        int left = 0;
        int sum = 0;
        int count = 0;

        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];

            while (sum > goal) {
                sum -= nums[left];
                left++;
            }

            count += right - left + 1;
        }

        return count;
    }
}


// 1. Initialize left = 0, sum = 0, count = 0.
// 2. Traverse the array using right.
// 3. Add nums[right] to sum.
// 4. While sum > goal:
//    - Remove nums[left] from the sum.
//    - Increment left.
// 5. Add right - left + 1 to count.
// 6. Return count.
// 7. Calculate atMost(goal) - atMost(goal - 1).

// return atMost(nums, goal) - atMost(nums, goal - 1);
// atMost() is a helper function that counts subarrays having a sum less than or equal to the given goal.

// Suppose goal = 2.
// Function	Sums included	Count
// atMost(nums, 2)	  0, 1, 2	 14
// atMost(nums, 1)	   0, 1	     10
// Difference	Only 2	4
// When we subtract both results, subarrays having sums 0 and 1 are eliminated.
// return 14 - 10;  // 4