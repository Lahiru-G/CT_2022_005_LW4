package Q7;
import java.util.Scanner;
public class Main {
    public static int countDigits(int number) {

        int count = 0;

        while(number!=0){
            number=number/10;
            count++;
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        while(true){
            System.out.println("Enter a number: ");
            int num = input.nextInt();

            if(num<0){
                break;
            }
            System.out.println("Digits: "+countDigits(num));
        }

    }
}
