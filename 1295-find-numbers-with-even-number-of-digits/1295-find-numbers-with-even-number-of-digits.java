class Solution {
    public int findNumbers(int[] nums) {
        int evendigitcount=0;

        for(int num : nums){
            int digits=0;
            while(num>0){
                num/=10;
                digits++;
            }
            if (digits%2==0){
                evendigitcount++;
            }
        }    
        return evendigitcount;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna