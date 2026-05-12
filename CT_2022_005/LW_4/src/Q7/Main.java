package Q7;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int number;

        do {

            System.out.print("Enter a number: ");
            number = input.nextInt();

            if (number >= 0) {

                int count = String.valueOf(number).length();

                System.out.println("Number of digits: " + count);
            }

        } while (number >= 0);

        System.out.println("Program stopped");
    }

}
