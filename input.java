
import java.util.Scanner;
public class input {
    public static void main(String[]args){
        Scanner Sc = new Scanner(System.in);
        int x = Sc.nextInt();
        int[] arr = new int[x];
        for(int i =0;i<arr.length;i++){
            arr[i] = Sc.nextInt();
        }
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i] + " ");
        }
    }
    
}
