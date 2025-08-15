
import java.util.Scanner;



public class prime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the no to check is it prime or not : ");
        int no = sc.nextInt();
        int c =0;
        for(int i=2;i<no;i++){
            if (no%i==0) {
                c=1;
                break;
            }
        }
        if (c==1) {
            System.out.println("the "+no+" is not prime ");
        }else{
            System.out.println("the "+no+" is prime");
        }
    }
}
