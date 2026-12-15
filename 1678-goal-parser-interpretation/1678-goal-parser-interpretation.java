class Solution {
    public String interpret(String command) {
        StringBuilder result = new StringBuilder();
        
        for (int i = 0; i < command.length(); i++) {
            if (command.charAt(i) == 'G') {
                result.append("G");
            } else if (command.charAt(i) == '(') {
                if (command.charAt(i + 1) == ')') {
                    result.append("o");
                    i++; // Skip the closing ')'
                } else {
                    result.append("al");
                    i += 3; // Skip "al)"
                }
            }
        }
        
        return result.toString();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna