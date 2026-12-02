import java.util.Arrays;
import java.util.Scanner;

public class ReverseArray {

    public static void reverse(int[] numbers) {
        if (numbers == null) {
            throw new IllegalArgumentException("Array must not be null.");
        }

        int left = 0;
        int right = numbers.length - 1;

        while (left < right) {
            int temp = numbers[left];
            numbers[left] = numbers[right];
            numbers[right] = temp;

            left++;
            right--;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Invalid size.");
            sc.close();
            return;
        }

        int[] numbers = new int[n];

        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }

        reverse(numbers);
        System.out.println(Arrays.toString(numbers));

        sc.close();
    }
}
