/*
Input: [2,3,1,1,4]
Output: 2
Explanation: The minimum number of jumps to reach the last index is 2.
Jump 1 step from index 0 to 1, then 3 steps to the last index.

Input: [2,3,0,1,4]
Output: 2
Explanation: The minimum number of jumps to reach the last index is 2.
Jump 1 step from index 0 to 1, then 3 steps to the last
*/

public class Solution {
    public int jump(int[] nums) {
        int jumps = 0; // Counts how many jumps we've made.
        int currentEnd = 0; // boundary of the current jump.
        int reach = 0; // boundary of the next jump.

        for (int i = 0; i < nums.length - 1; i++) {
            // STEP 1: Update the boundary of the next jump. This is the farthest we can reach from the current position.
            reach = Math.max(reach, i + nums[i]);

            // STEP 2: If we have reached the end of the current jump range, we need to make another jump
            if (i == currentEnd) {
                jumps++;
                currentEnd = reach;
            }
        }

        return jumps;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        int[] nums1 = { 2, 3, 1, 1, 4 };
        System.out.println(sol.jump(nums1)); // Output: 2

        int[] nums2 = { 2, 3, 0, 1, 4 };
        System.out.println(sol.jump(nums2)); // Output: 2
    }
}
