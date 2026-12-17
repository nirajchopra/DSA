class Solution {
    public int majorityElement(int[] nums) {

        int n = nums.length;
        int freq = 0, ans = 0;

        for(int i=0; i<n; i++){
            if(freq == 0){
                ans = nums[i];
            }
            if(ans == nums[i]){
                freq++;
            } else {
                freq--;
            }
        }
        return ans;

        // int n = nums.length;
        // Map<Integer, Integer> map = new HashMap<>();

        // for (int num : nums) {
        //     map.put(num, map.getOrDefault(num, 0) + 1);

        //     if (map.get(num) > n / 2) {
        //         return num;
        //     }
        // }

        // return -1;


        // int n = nums.length;

        // for(int val : nums){
        //     int freq = 0;

        //     for(int element : nums){
        //         if(element == val){
        //             freq++;
        //         }
        //     }

        //     if(freq > n/2){
        //         return val;
        //     }
        // }
        // return -1;

        // Arrays.sort(nums);
        // int n = nums.length;
        // int freq = 1, ans = nums[0];
        // for(int i=1; i<n; i++){
        //     if(nums[i] == nums[i-1]){
        //         freq++;
        //     } else {
        //         freq = 1;
        //         ans = nums[i];
        //     }

        //     if(freq  > n/2){
        //         return ans;
        //     }
        // }
        // return -1;

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna