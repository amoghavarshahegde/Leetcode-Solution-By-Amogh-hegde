class Solution {
    public int longestPalindrome(String s, String t) {
        int ans = 0;

        for (int i = 0; i <= s.length(); i++) {
            for (int j = i; j <= s.length(); j++) {
                for (int x = 0; x <= t.length(); x++) {
                    for (int y = x; y <= t.length(); y++) {

                        String str = s.substring(i, j) + t.substring(x, y);
                        String rev = new StringBuilder(str).reverse().toString();

                        if (str.equals(rev)) {
                            ans = Math.max(ans, str.length());
                        }
                    }
                }
            }
        }

        return ans;
    }
}