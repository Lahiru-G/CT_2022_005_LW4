package Q2;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("0.Magenta");
        System.out.println("1.Cyan");
        System.out.println("2.Red");
        System.out.println("3.Blue");
        System.out.println("4.Green");
        System.out.println("Select one color from the above list: ");
        int selection = sc.nextInt();

        switch (selection){
            case 0:
                System.out.println("Magenta");
                break;
            case 1:
                System.out.println("Cyan");
                break;
            case 2:
                System.out.println("Red");
                break;
            case 3:
                System.out.println("Blue");
                break;
            case 4:
                System.out.println("Green");
                break;
            default:
                System.out.println("invaliad");
        }
        System.out.println("color: "+selection);
    }


}
