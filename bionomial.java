
import java.util.Scanner;

public class bionomial {
    public static int factorial(int a){
        int product =1;
        for(int i=1;i<=a;i++){
            product = product*i;
        }
        return product;
         }

    public static int coeff(int a ,int b){
        int n = factorial(a);
        int r = factorial(b);
        int p = factorial(a-b);
        int total = n/(r*p);
        return total;
    }
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("what is the n : ");
        int no=sc.nextInt();
        System.out.println("what is the r : ");
        int no2 = sc.nextInt();

         
        int coefficient = coeff(no, no2);
        System.out.println(" The bionomial coefficient is : "+coefficient);


    }
}
