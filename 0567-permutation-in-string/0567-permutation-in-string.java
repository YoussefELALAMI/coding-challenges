class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();
        if(m < n) return false;

        HashMap<Character, Integer> freqS1 = new HashMap<>();

        for(int i = 0; i < n; i++){
            char c = s1.charAt(i);
            freqS1.put(c, freqS1.getOrDefault(c, 0) + 1);
        }

        int start = 0, end = n;

        while(end <= m){
            HashMap<Character, Integer> freqS2 = new HashMap<>();
            for(int i = start; i < end; i++){
                char c = s2.charAt(i);
                freqS2.put(c, freqS2.getOrDefault(c, 0) + 1);
            }
            if(matches(freqS1, freqS2)) return true;
            start++;
            end++;
        }

        return false;
    }

        public boolean matches(HashMap<Character, Integer> s1map, HashMap<Character, Integer> s2map) {
        for (char key : s1map.keySet()) {
            if (s1map.get(key) - s2map.getOrDefault(key, -1) != 0)
                return false;
        }
        return true;
    }
}