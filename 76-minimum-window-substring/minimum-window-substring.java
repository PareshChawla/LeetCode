class Solution {
    public String minWindow(String s, String t) {
        if(t.length() > s.length()) return "";
        int windowFreq[] = new int[128];
        int targetFreq[] = new int[128];
        int formed = 0;
        int required = t.length();
        int left = 0;
        int startIndex = 0;
        int minLength = Integer.MAX_VALUE;
        for(char c: t.toCharArray()) {
            targetFreq[c]++;
        }
        for(int right = 0; right < s.length(); right++) {
            char j = s.charAt(right);
            windowFreq[j]++;
            if(windowFreq[j] <= targetFreq[j]) {
                formed++;
            }
            while(formed == required) {
                int windowLength = right - left + 1;
                if(windowLength < minLength) {
                    minLength = windowLength;
                    startIndex = left;
                }
                char k = s.charAt(left);
                if(windowFreq[k] <= targetFreq[k]) {
                    formed--;
                }
                windowFreq[k]--;
                left++;
            }
        }
        return minLength==Integer.MAX_VALUE ? "" : s.substring(startIndex, startIndex + minLength);
    }
}