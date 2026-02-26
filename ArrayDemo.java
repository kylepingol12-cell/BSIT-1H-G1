import java.util.Scanner;

public class ArrayDemo{
    public static void main(String[] kyle) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the size of the array: ");
        int GLG = scanner.nextInt();

        int[] numbers = new int[GLG];

        for (int i = 0; i < GLG; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
        }

        System.out.println("\nArray elements are:");
        for (int i = 0; i < GLG; i++) {
            System.out.println("Element " + (i + 1) + ": " + numbers[i]);
        }

        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        System.out.println("Sum of all elements: " + sum);
    }
}