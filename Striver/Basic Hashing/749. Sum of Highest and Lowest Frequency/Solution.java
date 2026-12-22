
import java.util.HashMap;
import java.util.Map;

class Solution {
    public int sumHighestAndLowestFrequency(int[] nums) {

        Map<Integer, Integer> map = new HashMap<>();

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int maxFreq = Integer.MIN_VALUE;
        int minFreq = Integer.MAX_VALUE;


        for (Map.Entry<Integer, Integer> m : map.entrySet()) {
            if (m.getValue() > maxFreq) {
                maxFreq = m.getValue();
            }

            if (m.getValue() < minFreq) {
                minFreq = m.getValue();
            }

        }
        return minFreq + maxFreq;
    }

    public static void main(String[] args) {
        Solution sol = new Solution();
        int[] nums = {1, 2, 2, 3, 3, 3};
        System.out.println(sol.sumHighestAndLowestFrequency(nums)); // Output: 4
        // Explanation: The highest frequency is 3 (for number 3) and the lowest frequency is 1 (for number 1). 
        // Their sum is 3 + 1 = 4.
    }
}
/*
shouldn't it be ?

minFreq = m.getKey();

Read 
Completed with input: {
  "path": "C:\\Users\\rishav\\Desktop\\dsa-prep\\Striver\\Basic Hashing\\749. Sum of Highest and Lowest Frequency\\Solution.java"
}

Search for `minFreq|maxFreq`

Yes, the current code is correct. In this map, `m.getKey()` is the array value, while `m.getValue()` is how many times it occurs. Since you’re finding the lowest and highest **frequencies**, compare and assign `m.getValue()`.

For `{1, 2, 2, 3, 3, 3}`, the frequencies are `1`, `2`, and `3`, so the sum is `1 + 3 = 4`. Using `m.getKey()` would track array values instead. See `Solution.java`.
*/