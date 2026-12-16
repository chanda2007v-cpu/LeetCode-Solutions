class Solution {
    public boolean checkIfPangram(String sentence) {
        if (sentence.length() < 26) {
            return false;
        }
        
        boolean[] seen = new boolean[26];
        
        for (int i = 0; i < sentence.length(); i++) {
            char c = sentence.charAt(i);
            seen[c - 'a'] = true;
        }
      
        for (boolean exists : seen) {
            if (!exists) {
                return false;
            }
        }
        
        return true;    
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna