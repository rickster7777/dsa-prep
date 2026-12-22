//package lcd.foursum;

import java.util.HashSet;
import java.util.Set;

public class FourSum {

    private static boolean isVowel(char c){

        c = Character.toLowerCase(c);

        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
    }

    public static String reverseVowel(String s){

        int left = 0;
        int right = s.length() -1;

        char[] chars = s.toCharArray();

        while(left < right) {

            while(left < right && !isVowel(chars[left])){
                left++;
            }

            while(left < right && !isVowel(chars[right])){
                right--;
            }

            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;
            left++;
            right--;
        }

        return new String(chars);
    }

    public static int longestSubstring(String s){

        int n = s.length();

        int left = 0, right = 0, len = 0;

        Set<Character> set = new HashSet<>();

        while(right < n){

            if(!set.contains(s.charAt(right))){
                set.add(s.charAt(right));
                len = Math.max(len, right - left + 1);
                right++;
            } else {
                set.remove(s.charAt(left));
                left++;
            }

        }

        return len;

    }

    public static void main (String[] args) {

        String s = "IceCream";
        System.out.println(FourSum.reverseVowel(s));

        String testString = "abcabcbb";
        System.out.println(FourSum.longestSubstring(testString));

    }

}



