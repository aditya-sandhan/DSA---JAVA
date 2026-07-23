import java.util.*;

public class linear {
    public static int linearsearch(int num[], int key){
        for(int i = 0; i< num.length; i++){
            if(num[i] == key){
                return i;
            }
        }
        return -1;
    }


    public static void main(String[] args) {
        int num[]= {10,20,30,40,50,55,60,70};
        int key = 55;

        int index = linearsearch(num,key);
        if(index != -1){
            System.out.println("Key element found: "+index);
        }
        else{
            System.out.println("Element not in array");
        }
    }
}