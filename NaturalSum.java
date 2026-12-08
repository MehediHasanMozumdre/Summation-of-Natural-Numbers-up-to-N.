import java.util.Scanner;

public class NaturalSum {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int limit;
        long total = 0;

        System.out.print("Enter the limit: ");
        limit = input.nextInt();

        if (limit <= 0) {
            System.out.println("Enter a positive integer.");
        }
        else {
            int number = 1;

            while (number <= limit) {
                total += number;
                number++;
            }

            System.out.println("Total Sum = " + total);
        }

        input.close();
    }
}
