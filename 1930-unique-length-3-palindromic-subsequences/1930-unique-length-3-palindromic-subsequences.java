class Solution {
    public int countPalindromicSubsequence(String s) {
        Map<Character, Integer> firstOccurenceMap = new HashMap<>();
        Map<Character, Integer> lastOccurenceMap = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (!firstOccurenceMap.containsKey(ch)) {
                firstOccurenceMap.put(ch, i);
            }

            lastOccurenceMap.put(ch, i);
        }

        int count = 0;

        for (char ch : firstOccurenceMap.keySet()) {
            int firstOccurenceIdx = firstOccurenceMap.get(ch);
            int lastOccurenceIdx = lastOccurenceMap.get(ch);

            Set<Character> set = new HashSet<>();

            for (int i = firstOccurenceIdx + 1; i < lastOccurenceIdx; i++) {
                set.add(s.charAt(i));
            }

            count += set.size();
        }

        return count;
    }
}