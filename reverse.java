import java.util.*;

public class reverse {
    public static void reversearr(int num[]){
        int first = 0; 
        int last = num.length - 1;

        while(first < last){
            //swap
            int temp = num[last];
            num[last] = num[first];
            num[first] = temp;

            first++;
            last--;
        }
    }
    public static void main(String[] args) {
        int num[]= {2,4,6,8,10,12};

        reversearr(num); //i did forget this :D
        for(int i = 0; i<num.length ; i++){
            System.out.print(num[i]+" ");
        }
        System.out.println();
    }
}