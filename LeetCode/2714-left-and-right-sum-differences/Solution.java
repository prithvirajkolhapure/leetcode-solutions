class Solution {
    public int[] leftRightDifference(int[] nums) {

        int left = 0, right = 0;
        int[] ans = new int[nums.length];

        for (int x : nums) {
            right += x;
        }

        for (int i = 0; i < nums.length; i++) {

            right -= nums[i];

            ans[i] = Math.abs(left - right);

            left += nums[i];
        }

        return ans;
    }
}

// Initially:
// - left = 0
// - right = sum of all elements
// At every index:
// 1. Subtract the current element from right.
// 2. Calculate the absolute difference.
// 3. Add the current element to left.