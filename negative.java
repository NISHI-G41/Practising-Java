import java.util.*;
public class negative {
        public static void main(String[]args){
            Scanner Sc = new Scanner(System.in);
            int n = Sc.nextInt();
            int[] arr = new int[n];
            for(int i =0;i<arr.length;i++){
                arr[i] = Sc.nextInt();
            }
            for(int i = 0;i<arr.length;i++){
            if(arr[i]<0){
                System.out.print(arr[i]+" ");
            }
        }
    }
    }

