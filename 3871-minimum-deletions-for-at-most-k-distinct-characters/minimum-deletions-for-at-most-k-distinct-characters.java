
class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        // Count frequency
        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        // Store only non-zero frequencies
        int[] arr = new int[26];
        int distinct = 0;

        for (int f : freq) {
            if (f > 0) {
                arr[distinct++] = f;
            }
        }

        // No deletion required
        if (distinct <= k) {
            return 0;
        }

        // Sort frequencies
        java.util.Arrays.sort(arr, 0, distinct);

        // Remove characters with minimum frequency
        int deletions = 0;
        int remove = distinct - k;

        for (int i = 0; i < remove; i++) {
            deletions += arr[i];
        }

        return deletions;
    }
}
