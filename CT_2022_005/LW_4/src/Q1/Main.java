package Q1;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a;
        int b;
        int c;

        System.out.println("enter no: ");
        a = sc.nextInt();

        System.out.println("enter no: ");
        b = sc.nextInt();

        System.out.println("enter no: ");
        c = sc.nextInt();

        int smallest = a;
        if(smallest>b){
            smallest=b;
        }if(smallest>c){
            smallest=c;
        }
        System.out.println("smalest: "+smallest);



    }
}
