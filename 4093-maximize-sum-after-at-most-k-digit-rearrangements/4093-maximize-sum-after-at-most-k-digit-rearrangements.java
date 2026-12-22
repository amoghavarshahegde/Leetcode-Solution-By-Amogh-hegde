import java.util.*;

class Solution {
    public long maximizeSum(int[] nums, int k) {
        long sum = 0;
        int[] gain = new int[nums.length];

        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];
            sum += num;

            char[] a = ("" + num).toCharArray();
            Arrays.sort(a);

            int max = 0;
            for (int j = a.length - 1; j >= 0; j--)
                max = max * 10 + a[j] - '0';

            gain[i] = max - num;
        }

        Arrays.sort(gain);

        for (int i = 0; i < k && i < nums.length; i++)
            sum += gain[nums.length - 1 - i];

        return sum;
    }
}