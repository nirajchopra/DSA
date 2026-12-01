import java.util.*;

class Solution {
    ArrayList<Integer> findTwoElement(int arr[]) {

        HashSet<Integer> set = new HashSet<>();

        int repeating = -1;
        long actualSum = 0;

        for (int i = 0; i < arr.length; i++) {

            actualSum += arr[i];

            if (set.contains(arr[i])) {
                repeating = arr[i];
            }

            set.add(arr[i]);
        }

        long n = arr.length;

        long expectedSum = n * (n + 1) / 2;

        long missing = expectedSum - actualSum + repeating;

        ArrayList<Integer> list = new ArrayList<>();

        list.add(repeating);
        list.add((int) missing);

        return list;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna