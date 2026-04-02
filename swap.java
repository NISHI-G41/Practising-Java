import java.util.Scanner;
public class swap {
    public static void main(String[]args){
        Scanner Sc = new Scanner(System.in);
        int n = Sc.nextInt();
        if(n>0 && (n&(n-1))==0&& n %3 ==1){
            System.out.println("yes");
        }else{
            System.out.println("NO");
        }
    }
    
}
