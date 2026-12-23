class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> ans = new ArrayList<>();
        int[] freq = new int[26];

        for (char c : p.toCharArray()) {
            freq[c - 'a']++;
        }

        int left = 0;
        int count = p.length();

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);

            if (freq[c - 'a'] > 0) {
                count--;
            }
            freq[c - 'a']--;

            if (right - left + 1 > p.length()) {
                char ch = s.charAt(left);
                freq[ch - 'a']++;

                if (freq[ch - 'a'] > 0) {
                    count++;
                }
                left++;
            }

            if (count == 0) {
                ans.add(left);
            }
        }

        return ans;
    }
}
