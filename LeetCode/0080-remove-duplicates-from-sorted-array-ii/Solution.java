class Solution {
    public int removeDuplicates(int[] nums) {

        if (nums.length <= 2) {
            return nums.length;
        }

        int k = 2;

        for (int i = 2; i < nums.length; i++) {

            if (nums[i] != nums[k - 2]) {
                nums[k] = nums[i];
                k++;
            }
        }

        return k;
    }
}

// 1. If the array length is less than or equal to 2, return its length.
// 2. Initialize k = 2 because the first two elements are always valid.
// 3. Traverse the array starting from index 2.
// 4. Compare nums[i] with nums[k - 2].
// 5. If they are different:
//    - Copy nums[i] into nums[k].
//    - Increment k.
// 6. Otherwise, skip the current element.
// 7. Return k.