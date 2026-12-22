class Solution {

    // This Approach failed for one test case
    public String largestNumber(int[] nums) {

        // Step 1: Store number frequencies in a TreeMap
        Map<String, Integer> map = new TreeMap<>(
            (a, b) -> (b + a).compareTo(a + b)
        );

        for (int num : nums) {
            String key = String.valueOf(num);
            map.put(key, map.getOrDefault(key, 0) + 1);
        }

        // Step 2: Build the largest number
        StringBuilder sb = new StringBuilder();

        for (String key : map.keySet()) {
            int frequency = map.get(key);

            // Append the number according to its frequency
            for (int i = 0; i < frequency; i++) {
                sb.append(key);
            }
        }

        // Step 3: Handle leading zeros
        if (sb.charAt(0) == '0') {
            return "0";
        }

        return sb.toString();
    }

    // This Approach is correct

     public String largestNumberOptimal(int[] nums) {
    
            // Step 1: Convert int[] into String[]
            String[] arr = new String[nums.length];
    
            for (int i = 0; i < nums.length; i++) {
                arr[i] = String.valueOf(nums[i]);
            }
    
            // Step 2: Sort using custom comparator
            Arrays.sort(arr, (a, b) -> (b + a).compareTo(a + b));
    
            // Step 3: Handle all zeros
            if (arr[0].equals("0")) {
                return "0";
            }
    
            // Step 4: Build the largest number
            StringBuilder sb = new StringBuilder();
    
            for (String num : arr) {
                sb.append(num);
            }
    
            return sb.toString();
        }
}