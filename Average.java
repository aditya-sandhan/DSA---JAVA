import java.util.Scanner;

public class Average {
    public static int average(int a, int b, int c){
        int avg = (a+b+c)/3;
        return avg;
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter First number: ");
        int num1 = sc.nextInt();
        System.out.print("Enter Second number: ");
        int num2 = sc.nextInt();
        System.out.print("Enter Third number: ");
        int num3 = sc.nextInt();

        System.out.println("Average of Three Numbers: "+ average(num1, num2, num3) );
    }
}
