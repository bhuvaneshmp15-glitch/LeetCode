class Solution {
    public int minimumRecolors(String blocks, int k) {
       int left = 0;
        int right = k - 1;
        int count = 0;

        // Count white blocks in the first window
        for (int i = left; i <= right; i++) {
            if (blocks.charAt(i) == 'W') {
                count++;
            }
        }

        int min = count;

        // Slide the window
        while (right < blocks.length() - 1) {

            if (blocks.charAt(left) == 'W') {
                count--;
            }

            left++;
            right++;

            if (blocks.charAt(right) == 'W') {
                count++;
            }

            min = Math.min(min, count);
        }

        return min;
    }
}
