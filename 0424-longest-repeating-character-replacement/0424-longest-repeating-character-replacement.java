class Solution {
    public int characterReplacement(String s, int k) {
        int lo = 1, hi = s.length()+1;
        while (lo + 1 < hi) {
            int mid = lo + (hi - lo) / 2;
            if(validSubString(s, mid, k)) lo = mid;
            else hi = mid;
        }
        return lo;
    }

    private boolean validSubString(String s, int subStringLength, int k){
        HashMap<Character, Integer> freq = new HashMap<>();
        int maxFreq = 0;
        int start = 0;
        for(int end = 0; end < s.length(); end++){
            freq.put(s.charAt(end), freq.getOrDefault(s.charAt(end), 0) + 1);
            if(end + 1 - start > subStringLength) {
                int value = freq.get(s.charAt(start));
                freq.put(s.charAt(start), value - 1);
                start++;
            }
            maxFreq = Math.max(maxFreq, freq.get(s.charAt(end)));

            if(subStringLength - maxFreq <= k) return true;
        }
        return false;
    }
}