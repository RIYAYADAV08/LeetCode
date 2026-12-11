
class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int n = s.length();
        int m = t.length();

        int[] left = new int[n];
        int[] right = new int[n];

        Arrays.fill(left, -1);
        Arrays.fill(right, m);

        // Prefix matching
        int j = 0;

        for (int i = 0; i < n; i++) {
            while (j < m && s.charAt(i) != t.charAt(j)) {
                j++;
            }

            if (j < m) {
                left[i] = j++;
            } else {
                break;
            }
        }

        // Already a subsequence
        if (n == 0 || left[n - 1] != -1) {
            return true;
        }

        // Suffix matching
        j = m - 1;

        for (int i = n - 1; i >= 0; i--) {
            while (j >= 0 && s.charAt(i) != t.charAt(j)) {
                j--;
            }

            if (j >= 0) {
                right[i] = j--;
            } else {
                break;
            }
        }

        // Try replacing each character once
        for (int i = 0; i < n; i++) {

            int before = (i == 0) ? -1 : left[i - 1];
            int after = (i == n - 1) ? m : right[i + 1];

            if ((i == 0 || before != -1) &&
                (i == n - 1 || after != m) &&
                after - before > 1) {

                return true;
            }
        }

        return false;
    }
}
