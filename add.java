import java.util.Scanner;

public class add {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int size = scanner.nextInt();

        int[] matrix = new int[size];
        int sum = 0;

        System.out.println("Enter elements of the array");
        for (int i = 0; i < size; i++) {
            matrix[i] = scanner.nextInt();
            sum += matrix[i];
        }

        System.out.println("Sum of the array " + sum);

        scanner.close();
    }
}
