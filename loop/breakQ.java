package loop;
import java.util.*;
public class breakQ {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        
        
        while (true) { 
           int no=sc.nextInt(); 
           if (no%10==0) {
            continue;
           }
           System.out.println(no);
        }

    }
}
