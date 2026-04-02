import java.util.Scanner;
public class print{
    public static void main(String[]args){
        Scanner Sc = new Scanner(System.in);
        int n = Sc.nextInt();
        int[] arr = new int[n];
        for(int i =0;i<arr.length;i++){
            arr[i] = Sc.nextInt();
        }
            int product = 1;
            for(int i =0;i<arr.length;i++){
                product = product * arr[i];
            }
            System.out.println(product);
        }
    }