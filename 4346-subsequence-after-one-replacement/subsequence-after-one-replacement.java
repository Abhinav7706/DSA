class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();

        if (n > t.length()) return false;

        int i = 0, j = 0;

        for (int k = 0; k < t.length(); k++) {
            char ch = t.charAt(k);

            if (j < n && s.charAt(j) == ch) {
                j++;
            }

            j = Math.min(n, Math.max(j, i + 1));

            if (i < n && s.charAt(i) == ch) {
                i++;
            }
        }

        return j == n;
    }
}