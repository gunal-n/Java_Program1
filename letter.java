// Shifting Letters says that we have given a string s and an array shifts.
// Now for each shifts[i] = x, we want to shift the first i + 1 letters of s, x times. We have to return the final string after all shifts are applied.
// Example 1:
// Input: s = “abc”, shifts = [3,5,9]
// Output:”rpl”
// Explanation: We start with “abc”.
// •	After Shifting the first 1 letter of s by 3, we have “dbc”.
// •	After shifting the first 2 letters of s by 5, we have “igc”.
// •	After shifting the first 3 letters of s by 9, we have “rpl”.
// •	Hence “rpl” is our final answer.
// Example 2:
// Input: s = “aaa”, shifts = [1,2,3]
// Output:”gfd”
// Constraints:
// •	1 <= s.length <= 105
// •	s consists of lowercase English letters.
// •	shifts.length == s.length
// •	0 <= shifts[i] <= 109

import java.util.Scanner;

public class letter {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        int n = s.length();
        int[] shifts = new int[n];

        for (int i = 0; i < n; i++) {
            shifts[i] = sc.nextInt();
        }

        char[] result = s.toCharArray();

                long totalShift = 0;
        for (int i = n - 1; i >= 0; i--) {
            totalShift += shifts[i];
            totalShift %= 26; 
            result[i] = (char) ((result[i] - 'a' + totalShift) % 26 + 'a');
        }

        System.out.println(new String(result));

        sc.close();
     }
}
