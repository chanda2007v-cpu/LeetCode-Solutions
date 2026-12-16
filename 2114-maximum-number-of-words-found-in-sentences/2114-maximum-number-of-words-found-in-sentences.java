class Solution {
    public int mostWordsFound(String[] sentences) {
        int maxWords=0;
        for(String sentence : sentences) {
            int wordCount=sentence.split(" ").length;
            if(wordCount>maxWords){
                maxWords=wordCount;
            }
        }
        return maxWords;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna