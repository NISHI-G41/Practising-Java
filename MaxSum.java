import java.util.Scanner;
public class MaxSum {
    public static void main(String[]args){
        Scanner Sc = new Scanner(System.in);
        System.out.println("Enter number of elements:");
        int n = Sc.nextInt();
        int[] arr = new int[n];
        for(int i =0;i<arr.length;i++){
            arr[i] = Sc.nextInt();
        }
        System.out.println("Enter Window Size:");
        int k = Sc.nextInt();
        int windowsum = 0;
        int maxsum;
        //first window sum
        for(int i =0;i<k;i++){
            windowsum+=arr[i];
        }
        maxsum = windowsum;
        for(int i =k;i<n;i++){
              windowsum = windowsum - arr[i-k] + arr[i];
              if(windowsum>maxsum){
                maxsum = windowsum;
              }
        }
        System.out.println("Maximum Sum of Subarray is:"+ maxsum); 
    }
}
