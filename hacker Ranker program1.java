import java.util.*;

public class Solution {

    public static String reverseShuffleMerge(String s) {

        int[] freq = new int[26];
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        int[] required = new int[26];
        for (int i = 0; i < 26; i++) {
            required[i] = freq[i] / 2;
        }

        int[] used = new int[26];
        char[] stack = new char[s.length()];
        int top = -1;

        for (int i = s.length() - 1; i >= 0; i--) {

            char c = s.charAt(i);
            int idx = c - 'a';

            freq[idx]--;

            if (used[idx] == required[idx]) {
                continue;
            }

            while (top >= 0 &&
                   stack[top] > c &&
                   used[stack[top] - 'a'] - 1 + freq[stack[top] - 'a'] >= required[stack[top] - 'a']) {

                used[stack[top] - 'a']--;
                top--;
            }

            stack[++top] = c;
            used[idx]++;
        }

        return new String(stack, 0, top + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.println(reverseShuffleMerge(s));
    }
}
