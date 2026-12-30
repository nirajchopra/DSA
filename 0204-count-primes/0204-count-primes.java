
class Solution {
    public int countPrimes(int n) {

        boolean[] isPrime = new boolean[n];

        // Step 1: Initially mark all numbers as prime
        for (int i = 2; i < n; i++) {
            isPrime[i] = true;
        }

        int count = 0;

        // Step 2: Check prime numbers
        for (int i = 2; i < n; i++) {

            if (isPrime[i]) {
                count++;

                // Step 3: Mark multiples as non-prime
                for (int j = i * 2; j < n; j += i) {
                    isPrime[j] = false;
                }
            }
        }

        return count;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna