class Solution {
    public String reorganizeString(String s) {
        int n = s.length();
        int[] freq = new int[26];
        int maxIdx = 0;

        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }
        for (int i = 1; i < 26; i++) {
            if (freq[i] > freq[maxIdx]) maxIdx = i;
        }

        if (freq[maxIdx] > (n + 1) / 2) return "";

        char[] res = new char[n];
        int idx = 0;

        while (freq[maxIdx] > 0) {
            res[idx] = (char) (maxIdx + 'a');
            idx += 2;
            freq[maxIdx]--;
        }

        for (int i = 0; i < 26; i++) {
            while (freq[i] > 0) {
                if (idx >= n) idx = 1;
                res[idx] = (char) (i + 'a');
                idx += 2;
                freq[i]--;
            }
        }

        return new String(res);
    }
}