//645. Set Mismatch




class Solution {
    public int[] findErrorNums(int[] nums) {

        int n = nums.length;
        int expectedSum = n * (n + 1) / 2;

        int uniqueSum = 0;
        int duplicate = 0;

        Set<Integer> set = new HashSet<>();

        for (int num : nums) {
            if (!set.add(num)) {
                duplicate = num;
            }
        }

        for (int num : set) {
            uniqueSum += num;
        }

        int missing = expectedSum - uniqueSum;

        return new int[]{duplicate, missing};
    }
}
