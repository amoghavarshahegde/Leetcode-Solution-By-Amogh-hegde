class Solution {
    public int strongPasswordChecker(String s) {
        int n = s.length();

        boolean l = false, u = false, d = false;

        for (char c : s.toCharArray()) {
            if (Character.isLowerCase(c)) l = true;
            if (Character.isUpperCase(c)) u = true;
            if (Character.isDigit(c)) d = true;
        }

        int missing = (l ? 0 : 1) + (u ? 0 : 1) + (d ? 0 : 1);

        int replace = 0, one = 0, two = 0;

        for (int i = 0; i < n;) {
            int j = i;

            while (i < n && s.charAt(i) == s.charAt(j))
                i++;

            int len = i - j;

            if (len >= 3) {
                replace += len / 3;

                if (len % 3 == 0) one++;
                else if (len % 3 == 1) two++;
            }
        }

        if (n < 6)
            return Math.max(missing, 6 - n);

        if (n <= 20)
            return Math.max(missing, replace);

        int del = n - 20;

        replace -= Math.min(del, one);
        replace -= Math.min(Math.max(del - one, 0), two * 2) / 2;
        replace -= Math.max(0, del - one - two * 2) / 3;

        return del + Math.max(missing, replace);
    }
}