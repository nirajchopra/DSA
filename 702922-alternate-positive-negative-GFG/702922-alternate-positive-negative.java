import java.util.*;

class Solution {
void rearrange(int[] arr) {

    ArrayList<Integer> positive = new ArrayList<>();
    ArrayList<Integer> negative = new ArrayList<>();

    for (int num : arr) {
        if (num >= 0) {
            positive.add(num);
        } else {
            negative.add(num);
        }
    }

    int index = 0;
    int p = 0;
    int n = 0;

    while (p < positive.size() && n < negative.size()) {
        arr[index++] = positive.get(p++);
        arr[index++] = negative.get(n++);
    }

    while (p < positive.size()) {
        arr[index++] = positive.get(p++);
    }

    while (n < negative.size()) {
        arr[index++] = negative.get(n++);
    }
}


}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna