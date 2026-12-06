class Solution {
    public int numRabbits(int[] answers) {

        int[] count = new int[1000];

        int total = 0;

        for (int x : answers) {
            count[x]++;

            if (count[x] == 1) {
                total += x + 1;
            }

            if (count[x] == x + 1) {
                count[x] = 0;
            }
        }

        return total;
    }
}