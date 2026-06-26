import java.util.*;

public class IsEven {
    public static boolean isEven(int n){
        return n % 2 == 0;
    }

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        
        if (isEven(n)){
            System.out.println("The Number is Even");
        }
        else{
            System.out.println("The Number is Odd");
        }
        sc.close();
    }
}
