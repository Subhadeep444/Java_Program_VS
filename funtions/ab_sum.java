package funtions;

public class ab_sum {
    public static int sumab( int a,int b ){
        int sum=a+b;
        return sum;
    }
    public static void sum2ab( int a,int b ){
        int sum=a+b;
        System.out.println( "the sum of ("+a+"+"+b+") = "+sum);
    }

    public static void main(String[] args) {
        System.out.println(sumab(2, 3));
        sum2ab(4, 89);
    }
}
