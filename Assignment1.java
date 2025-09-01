import java.util.Scanner;

public class Main {

    // checking if all characters in substring are unique
    private static boolean UniqueSubstring(String s, int start, int end) {
        for (int i = start; i <= end; i++) {
            for (int j = i + 1; j <= end; j++) {
                if (s.charAt(i) == s.charAt(j)) {
                    return false;
                }
            }
        }
        return true;
    }

    public static int lengthOfLongestSubstring(String s) {
        int n = s.length();
        int maxLen = 0;

        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                if (UniqueSubstring(s, i, j)) {
                    int currentLen = j - i + 1;
                    if (currentLen > maxLen) {
                        maxLen = currentLen;
                    }
                }
            }
        }

        return maxLen;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string:");
        String str = scanner.nextLine();

        int maxLen = lengthOfLongestSubstring(str);
        System.out.println("Length of longest substring without repeating characters: " + maxLen);

       
    }
}
