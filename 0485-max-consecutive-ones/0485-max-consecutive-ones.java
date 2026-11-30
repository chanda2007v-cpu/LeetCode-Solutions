class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int maxcount=0;
        int currcount=0;
        for (int num : nums){
            if(num==1){
                currcount++;
                if(currcount>maxcount){
                    maxcount=currcount;
                }
            }
            else{
                currcount=0;
            }
        }
        return maxcount;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna