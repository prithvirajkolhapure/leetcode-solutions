class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        long sum = 0;
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];//Add the current element to the window.

            if (i >= k)
                sum -= arr[i - k];//When the window exceeds size k, remove the oldest element.

            if (i >= k - 1 && sum >= (long) k * threshold)
                count++;
        }

        return count;
    }
}


// if (i >= k - 1 && sum >= (long) k * t)
//     ans++;
// - i >= k - 1 ensures the window contains exactly k elements.
// - sum >= k * t checks the average condition.
// - (long) prevents integer overflow during multiplication.