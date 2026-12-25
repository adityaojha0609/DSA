class Solution {
    public int longestOnes(int[] nums, int k) {
        int prev = 0;
        int curr = 0;
        int max = 0;
        int count = 0;

        while(curr < nums.length) {
            if(nums[curr] == 0) {
                count++;
            }

            while(count > k) {
                if(nums[prev] == 0) {
                    count--;
                }
                prev++;
            }

            int ans = curr - prev + 1;
            max = Math.max(ans, max);

            curr++;
        }

        return max;
    }
}