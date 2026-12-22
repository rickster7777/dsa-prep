/*
Sample input 1:
char[] s = {'t','h','e',' ','s','k','y',' ','i','s',' ','b','l','u','e'};

Sample output 1:
{'b','l','u','e',' ','i','s',' ','s','k','y',' ','t','h','e'}

Sample input 2:
char[] s = {'a',' ','b'};

Sample output 2:
{'b',' ','a'}

Approach: Two reversals
1. Reverse the entire character array.
2. Reverse each individual word to restore the characters within each word.
*/
class Solution {
    public void reverseWords(char[] s) {

        // Step 1: Reverse the entire character array
        reverse(s, 0, s.length - 1);

        // Step 2: Reverse each individual word
        int start = 0;

        for (int i = 0; i <= s.length; i++) {

            if (i == s.length || s[i] == ' ') {

                reverse(s, start, i - 1);

                start = i + 1;
            }
        }
    }

    // Helper method to reverse characters
    private void reverse(char[] s, int left, int right) {

        while (left < right) {

            char temp = s[left];
            s[left] = s[right];
            s[right] = temp;

            left++;
            right--;
        }
    }
}
