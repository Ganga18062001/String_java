package Basicjava;

public class Equal {
    public static void main(String[] args) {
//        System.out.println("==");
        String s1 = new String("Bharat");
        String s2 = new String("Bharat");

        String s3 = "Java";
        String s4 = "Java";

        System.out.println("==");
        System.out.println(s1 == s2);
        System.out.println(s3==s4);
        System.out.println(s1.equals(s2));

        System.out.println("StringBuffer");
        StringBuffer s5 = new StringBuffer("Karle");
        StringBuffer s6 = new StringBuffer("Karle");

        System.out.println(s5 == s6);
        System.out.println(s5.equals(s6));
    }
}
