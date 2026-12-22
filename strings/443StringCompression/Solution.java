class Solution {
    public int compress(char[] chars) {

        int read = 0;
        int write = 0;

        while (read < chars.length) {

            // Step 1: Store the starting position of the group
            int start = read;

            // Step 2: Skip consecutive duplicate characters
            while (read < chars.length - 1 &&
                   chars[read] == chars[read + 1]) {
                read++;
            }

            // Step 3: Calculate frequency
            int count = read - start + 1;

            // Step 4: Write the character
            chars[write++] = chars[start];

            // Step 5: Write frequency if greater than 1
            if (count > 1) {
                for (char digit : String.valueOf(count).toCharArray()) {
                    chars[write++] = digit;
                }
            }

            // Step 6: Move to the next group
            read++;
        }

        // Step 7: Return compressed length
        return write;
    }

    public static void main(String[] args) {

//         EX 1
// Input:  ['a','a','b','b','c','c','c']
// Output: ['a','2','b','2','c','3']

// EX 2
// Input:  ['a','a','a','b','b','c']
// Output: ['a','3','b','2','c']

// EX 3
// Input:  ['a']
// Output: ['a']

    }
}