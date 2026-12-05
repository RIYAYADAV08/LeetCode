class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();

        for (char c : s.toCharArray()) {
            int n = sb.length();

            if (n > 0) {
                char last = sb.charAt(n - 1);

                if (Math.abs(last - c) == 1 ||
                    Math.abs(last - c) == 25) {
                    sb.deleteCharAt(n - 1);
                    continue;
                }
            }

            sb.append(c);
        }

        return sb.toString();
    }
}