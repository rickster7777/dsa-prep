/*
N = 6, array[] = {9, -3, 3, -1, 6, -5}
Result: 5

Explanation: The following subarrays sum to zero:
- {-3, 3}
- {-1, 6, -5}
- {-3, 3, -1, 6, -5}
The length of the longest subarray with sum zero is 5.

Example 2:
Input: N = 8, array[] = {6, -2, 2, -8, 1, 7, 4, -10}
Result: 8

Explanation:

Subarrays with sum zero:
- {-2, 2}
- {-8, 1, 7}
- {-2, 2, -8, 1, 7}
- {6, -2, 2, -8, 1, 7, 4, -10}
The length of the longest subarray with sum zero is 8.
*/

// This problem is bit similar to 560. subarrays sum equals K.


/*

maxi = i + 1;
while storing maxi first time + 1 is added
then why not here ?
maxi = Math.max(maxi, i - mpp.get(sum));


The `+1` is needed only when the subarray starts at index `0`.

- **`sum == 0`:** The subarray is `[0..i]`, so its length is `i - 0 + 1`, or `i + 1`.
- **Repeated prefix sum:** If the sum was previously seen at index `j`, the zero-sum subarray is `[j + 1..i]`. Its length is `i - (j + 1) + 1`, which simplifies to `i - j`.

For example, if `j = 0` and `i = 2`, the subarray is indices `1..2`—length `2`, not `3`.

*/
import java.util.HashMap;
import java.util.Map;

public class Solution {
    // compute length of the longest subarray with sum 0
    public int maxLen(int[] nums, int n) {
        // map prefix sum -> first index seen
        Map<Integer, Integer> mpp = new HashMap<>();
        // best length so far
        int maxi = 0;
        // running prefix sum
        int sum = 0;

        // iterate over the array
        for (int i = 0; i < n; i++) {
            // update running sum
            sum += nums[i];

            // STEP 1: if sum is zero, subarray [0..i] has zero sum
            if (sum == 0) {
                // update best length
                maxi = i + 1;
            }
            // otherwise check if this sum was seen before
            else {
                // STEP 2: when seen, zero-sum segment between previous index + 1 and i
                if (mpp.containsKey(sum)) {
                    // maximize length
                    maxi = Math.max(maxi, i - mpp.get(sum));
                }
                // STEP 3: first time seeing this sum
                else {
                    // record index
                    mpp.put(sum, i);
                }
            }
        }

        // return best length
        return maxi;
    }

    public static void main(String[] args) {
        // sample input
        int[] nums = new int[]{9, -3, 3, -1, 6, -5};
        // compute size
        int n = nums.length;
        // compute result
        int ans = new Solution().maxLen(nums, n);
        // print result
        System.out.println(ans);
        // output: 5
        // 
    }
}
