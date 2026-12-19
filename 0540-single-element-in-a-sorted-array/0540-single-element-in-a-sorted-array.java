class Solution {
    public int singleNonDuplicate(int[] nums) {

        // int n = nums.length;

        // int start = 0;
        // int end = n - 1;

        // while (start < end) {

        //     int mid = start + (end - start) / 2;

        //     // Make mid even
        //     if (mid % 2 == 1) {
        //         mid--;
        //     }

        //     if (nums[mid] == nums[mid + 1]) {
        //         start = mid + 2;
        //     } else {
        //         end = mid;
        //     }
        // }

        // return nums[start];


        int xorResult = 0;


           // XOR all elements: duplicates cancel out, single remains
           for (int num : nums) {
               xorResult ^= num; // XOR operation
           }
           return xorResult;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna