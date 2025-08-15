public class qu345 {
    public static void main(String[] args) {
        //no error bez any alphabet or _ / $
        int $ = 24;
        System.out.println($);
        byte b=4;
        char c='a';
        short s = 512;
        int i = 1000;
        float f = 3.14f;
        double d = 99.9954;
        //expresion
        System.out.println((f*b)+(i%c)-(d*s));
        //18% gst
        System.out.println("the 18% gst is "+
            i*0.18
        );
    }
}
