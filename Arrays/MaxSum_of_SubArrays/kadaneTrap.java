import java.util.*;

public class kadaneTrap {
    public static void trap(int numbers[]) {
        int cs = 0;
        int ms = Integer.MIN_VALUE;

        for(int i=0; i < numbers.length; i++){
            cs += numbers[i];
            ms = Math.max(cs,ms);

            if (cs<0){
                cs = 0;
            }
        }
        System.out.println("Max sum: "+ ms);
    }
    public static void main(String[] args) {
        int numbers[]= {-2,-4,-3,-5,-1};
        trap(numbers);
    }
}