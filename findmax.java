import java.util.Scanner;

public class FindMaximum {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of elements in the array: ");
        int size = input.nextInt();

        int[] numbers = new int[size];

        for (int i = 0; i < size; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            numbers[i] = input.nextInt();
        }

        int max = numbers[0];
        int index = 0;

        for (int i = 1; i < size; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
                index = i;
            }
        }

        System.out.println("\n===== RESULTS =====");
        System.out.println("Maximum Value: " + max);
        System.out.println("Index Position: " + index);

        input.close();
    }
}
