import java.util.Scanner;

public class problem1 {
    public static int maxCyclicSum(String s) {
        int n = s.length();
        String doubled = s + s;
        int[] freq = new int[26]; // to track character frequency
        int left = 0;
        int currentSum = 0;
        int maxSum = 0;
        for (int right = 0; right < doubled.length(); right++) {
            char ch = doubled.charAt(right);
            int idx = ch - 'a';
            freq[idx]++;
            currentSum += (idx + 1);
            // shrink window if duplicate OR length > n
            while (freq[idx] > 1 || (right - left + 1) > n) {
                char leftChar = doubled.charAt(left);
                int leftIdx = leftChar - 'a';
                freq[leftIdx]--;
                currentSum -= (leftIdx + 1);
                left++;
            }
            maxSum = Math.max(maxSum, currentSum);
        }
        return maxSum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the string : ");
        String s = sc.nextLine();
        System.out.println(maxCyclicSum(s));
    }
}
