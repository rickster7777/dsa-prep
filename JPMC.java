/*
Input:
nums = [1, -1, 5, -2, 3]
k = 3

Output:
4

Explanation:
[1, -1, 5, -2] sums to 3
*/

import java.util.HashMap;
import java.util.Map;

public class JPMC {

    // correct sol
    public static int longestSubarray(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();

        // STEP 1: initializing variables and map.
        int sum = 0;
        int maxLen = 0;

        map.put(0, -1); // important for subarrays starting at index 0

        for (int i = 0; i < nums.length; i++) {

            sum += nums[i];

            // STEP 2: check if (sum - k) exists in the map. If it does, we found a subarray that sums to k.
            if (map.containsKey(sum - k)) {
                int len = i - map.get(sum - k);
                maxLen = Math.max(maxLen, len);
            }

            // STEP 3: Store the current sum in the map if it doesn't already exist.
            // We only want to store the first occurrence of each sum to maximize the length of the subarray.
            if (!map.containsKey(sum)) {
                map.put(sum, i);
            }
        }

        return maxLen;
    }

    /*
     * What if the interviewer asks this variant:
     * 
     * Return the number of subarrays whose sum equals k instead of the longest
     * length.
     * 
     * Example:
     * 
     * nums = [1,1,1]
     * k = 2
     * 
     * Output:
     * 
     * 2
     */

    public int subarraySum(int[] nums, int k) {

        Map<Integer, Integer> map = new HashMap<>();

        // STEP 1: Instead of maxLen we use a count variable to track the number of subarrays that sum to k.
        map.put(0, 1);

        int sum = 0;
        int count = 0;

        for (int num : nums) {

            sum += num;

            // STEP 2: check if (sum - k) exists in the map. If it does, 
            // we get number of subarrays that sum to k.
            if (map.containsKey(sum - k)) {
                count += map.get(sum - k);
            }

            // STEP 3: Store the current sum in the map. 
            // No need to check if it exists or not, because we want to count all occurrences of the same sum.
            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }

        return count;
    }

    public static void main(String args[]) {

        int[] nums = { 1, -1, 5, -2, 3 };
        int k = 3;

        int sum = 0;
        int max = 0;

        int i = 0, j = 0;

        while (j < nums.length) {
            sum += nums[j];

            if (sum == k) {
                max = Math.max(max, i - j + 1);
            } else if (sum > k) {
                sum -= nums[i];
                i++;
            }
            j++;
        }

        System.out.println(max);
    }

}


/*
In longestSubarray is initialized with
map.put(0, -1);

and subarraySum is with
map.put(0, 1);
does this makes difference ?

Yes, it makes a significant difference.

    - `map.put(0, -1)` initializes **prefix-sum → earliest index**.
    - The `-1` represents the position **before the array starts**.
    - Used when calculating the **length** of a subarray:
    ```java
    length = i - map.get(prefixSum - k);
    ```
    - Example: `[3, 1, 2]`, `k = 3`
    - At `i = 0`, prefix sum is `3`
    - Difference `3 - 3 = 0`
    - Using `-1` gives length `0 - (-1) = 1`

    - `map.put(0, 1)` initializes **prefix-sum → frequency**.
    - The `1` represents one prefix sum of zero: the empty prefix.
    - Used when **counting** subarrays:
    ```java
    count += map.get(prefixSum - k);
    ```

    - Example: `[1, 1]`, `k = 2`
    - When the prefix sum reaches `2`, `prefixSum - k = 0`
    - That occurrence of `0` means `[1,1]` itself is a valid subarray.
    - The count must therefore start from `1`.

The only reason they share `map.put(0, ...)` is that both problems handle subarrays beginning at index `0`. The stored values mean different things:

```text
Subarray length:  Map<prefixSum, earliestIndex>
Subarray count:   Map<prefixSum, occurrenceCount>
```

In first case what if the array is [0,0,0,0,] and k = 0

i=0: prefixSum=0  → length=0-(-1)=1
i=1: prefixSum=0  → length=1-(-1)=2
i=2: prefixSum=0  → length=2-(-1)=3
i=3: prefixSum=0  → length=3-(-1)=4

The result is 4, which is correct. The key point is that for length problems, you must store the sum only if it is first seen.
 */


/*
Let's Move to Question 2 (Harder)

👨‍💼 Interviewer

Design a Rate Limiter.

Requirement:

Limit a user to 100 requests per minute.

Questions:

How would you implement this in a single server?

How would you implement it in a distributed system?

Explain your approach step by step.

(Think like a backend engineer with 5 YOE, not just coding.)

*/