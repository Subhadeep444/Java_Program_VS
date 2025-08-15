
import java.util.Scanner;

public class odd {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int count;
        int evensum=0;
        int oddsum=0;
        do {
            System.out.print("enter a number for sum in even or odd : ");
            int num=sc.nextInt();
            if (num%2==0) {
                evensum+=num;
            }else{
                oddsum+=num;
            }
            System.out.println("enter 1 to continue entering or 0 to end  : " );
            count =sc.nextInt();
        } while (count==1);
        System.out.println("sum of even no : "+evensum);
        System.out.println("sum of odd on : "+oddsum);
    }
}
