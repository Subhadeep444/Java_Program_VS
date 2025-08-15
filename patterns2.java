public class patterns2 {
    public static void main(String[] args) {
         for (int i =5;i>0;i--) {    // for (int i=1;i<=n;i++)
            for(int j=1;j<=i;j++){   // for(int j=1;j<=n-i+1;j++)
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
