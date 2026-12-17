class Solution {
    public int lengthOfLongestSubstring(String s) {

        int [] charFrequency = new int[128];
        int left =0;
        int right =0;
        int maxCount = 0;

        while( right < s.length()){

            while(charFrequency[s.charAt(right)] > 0){

                charFrequency[s.charAt(left)]--;
                left++;
            }
            charFrequency[s.charAt(right)]++;
            maxCount = Math.max(maxCount,right-left+1);
            right++;
        }

        return maxCount;
        
    }
}
