import java.util.Scanner;
public class LinearSearch{
    public static void main(String[]args){
        Scanner Sc = new Scanner(System.in);
        System.out.println("Enetr number of elements:");
        int x = Sc.nextInt();
        System.out.println("Enter the elements of array:");
        int[] arr = new int[x];
        for(int i=0;i<arr.length;i++){
           arr[i] = Sc.nextInt(); 
        }
        int data = 5;
        boolean found = false;
        for(int i =0;i<arr.length;i++){
            if(arr[i]==data){
                found = true;
                break;
            }
        }
        if(found){
                System.out.println("yes ");
            }else{
                System.out.println("No");
            }
        }
    }
