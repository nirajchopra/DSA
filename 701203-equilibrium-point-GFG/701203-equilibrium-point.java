class Solution {
    public static int findEquilibrium(int arr[]) {
        int totalSum = 0;
        int leftSum = 0;
        
        for(int i=0; i<arr.length; i++){
            totalSum += arr[i];
        }
       
        
        for(int i=0; i<arr.length; i++){
            int rightSum = totalSum - leftSum - arr[i];
            
            if(leftSum == rightSum){
                return i;
            }
            
            leftSum += arr[i];
        }
        return -1;
        
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna