import java.util.Scanner;
public class DecimalToBinary{
    public static void main(String[]args){
        Scanner Sc = new Scanner(System.in);
        int n = Sc.nextInt();
        String binary = " ";
        if(n==0){
        binary = "0";
    }else{
        while(n>0){
            int r = n%2;
            binary = r + binary;
            n = n/2;
        }
    }
    System.out.println("Equivalent Binary is:"+ binary);
}
}