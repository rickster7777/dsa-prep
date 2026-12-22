/*
input : nums = [2,3,1,1,4]
output : true
Explanation: Jump 1 step from index 0 to 1, then 3 steps to the last index.

input : nums = [3,2,1,0,4]
output : false
explanation: You will always arrive at index 3 no matter what. Its maximum jump length is 0, which makes it impossible to
reach the last index.

Let's put the entire algorithm into one mental model
The three questions
1. Can I stand at this index?
   if (i > reach) return false;
if i > reach you can't reach this index.
   If not, we are stuck.

Meaning:
- i = the index we are currently trying to process.
- reach = the farthest index we can currently reach.
If i > reach, it means our current position is beyond our maximum reachable boundary.

Therefore, we cannot get to this index, and we're stuck.

One important distinction:
If i == reach, we CAN reach that index. So the condition uses > and not >=.


2. Can this index extend my maximum reach?
   reach = Math.max(reach, i + nums[i]);

   Keep whichever is farther: the old reach or the new reach.

3. Have I reached the destination?
   if (reach >= nums.length - 1) return true;
   If yes, we're done
*/

public class Solution {
    public boolean canJump(int[] nums) {

        // My approach
        for (int i = 0; i < nums.length; i++) {

            if (nums[i] >= nums.length) {
                return true;
            }

            int maxIndex = i;

            for (int j = i + 1; j <= nums[i]; j++) {

                if (nums[j] > nums[i]) {
                    maxIndex = j;
                }
            }

            if ((nums.length - 1) - maxIndex >= nums[maxIndex]) {
                return true;
            }

        }

        return false;
    }

    // Correct solution
    public boolean canJump1(int[] nums) {
        int reach = 0;

        for (int i = 0; i < nums.length; i++) {

            // STEP 1: If the current index is greater than the maximum reachable index, 
            // it means we are stuck and cannot proceed further
            if (i > reach) // you're stuck before i
                return false;

            // STEP 2: Update the maximum reachable index
            reach = Math.max(reach, i + nums[i]);

            // STEP 3: If the maximum reachable index is greater than or equal to the last index,
            // it means we can reach the end of the array
            if (reach >= nums.length - 1) // can reach or pass the end
                return true;
        }
        return true;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        int[] nums = { 2, 3, 1, 1, 4 };
        System.out.println(sol.canJump1(nums)); // Output: true
        // explanation: Jump 1 step from index 0 to 1, then 3 steps to the last index.
        System.out.println(sol.canJump1(new int[] { 3, 2, 1, 0, 4 })); // Output: false
        // explanation: You will always arrive at index 3 no matter what. Its maximum jump length is 0, 
        // which makes it impossible to reach the last index.
    }
}
