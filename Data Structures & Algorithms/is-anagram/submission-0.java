class Solution {
    public boolean isAnagram(String s, String t) {
        // Anagrams must be the exact same length
        if (s.length() != t.length()) {
            return false;
        }

        Map<Character, Integer> countMap = new HashMap<>();

        // Count character frequencies in string s
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            countMap.put(c, countMap.getOrDefault(c, 0) + 1);
        }

        // Subtract character frequencies using string t
        for (int i = 0; i < t.length(); i++) {
            char c = t.charAt(i);
            
            // If character isn't in the map or its count is already 0, not an anagram
            if (!countMap.containsKey(c) || countMap.get(c) == 0) {
                return false;
            }
            
            countMap.put(c, countMap.get(c) - 1);
        }

        return true;
    }
}
