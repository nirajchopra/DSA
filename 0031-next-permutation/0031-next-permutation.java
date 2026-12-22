class Solution {
    public void nextPermutation(int[] nums) {
        int n = nums.length;
        int i = -1;

        // Step 1: Find breakpoint
        for (int idx = n - 2; idx >= 0; idx--) {
            if (nums[idx] < nums[idx + 1]) {
               i = idx;
               break;
            }
        }

        // Step 2: If no breakpoint, reverse whole array
        if (i == -1) {
           reverse(nums, 0, n - 1);
           return;
        }

        // Step 3: Find next greater element
        for (int j = n - 1; j > i; j--) {
            if (nums[j] > nums[i]) {
               // Step 4: Swap
               int temp = nums[i];
               nums[i] = nums[j];
               nums[j] = temp;
               break;
            }
        }

       // Step 5: Reverse suffix
       reverse(nums, i + 1, n - 1);
    }

    // Helper function to reverse array
    public static void reverse(int[] nums, int start, int end) {
        while (start < end) {
           int temp = nums[start];
           nums[start] = nums[end];
           nums[end] = temp;
           start++;
           end--;
        }
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna