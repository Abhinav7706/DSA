
class Solution {
    public long appealSum(String s) {
        int n = s.length();

        int[] lastSeen = new int[26];
        java.util.Arrays.fill(lastSeen, -1);

        long result = 0;
        long appeal = 0;

        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            int idx = ch - 'a';

            // New contribution of current character
            appeal += i - lastSeen[idx];

            // Update last seen index
            lastSeen[idx] = i;

            // Add appeal of all substrings ending at i
            result += appeal;
        }

        return result;
    }
}
