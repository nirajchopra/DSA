class Solution {
    public int unvisitedLeaves(int[] arr, int k) {

        boolean[] visited = new boolean[k + 1];

        for (int i = 0; i < arr.length; i++) {

            int strength = arr[i];

            if (strength > k) {
                continue;
            }

            for (int j = strength; j <= k; j += strength) {
                visited[j] = true;
            }
        }

        int count = 0;

        for (int i = 1; i <= k; i++) {

            if (!visited[i]) {
                count++;
            }
        }

        return count;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna