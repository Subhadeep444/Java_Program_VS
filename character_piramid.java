public class character_piramid {
    public static void main(String[] args) {
        int no =5;
        char ch='A';
         for (int i=1;i<=no;i++) {
            for(int j=1;j<=i;j++){
                System.out.print(ch);
                ch++;
            }
            System.out.println();
        }
    }
}
