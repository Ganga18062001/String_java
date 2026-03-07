package Basicjava;

public class Equal {
    public static void main(String[] args) {
//        System.out.println("==");
        String s1 = new String("Bharat");
        String s2 = new String("Bharat");

        System.out.println("==");
        System.out.println(s1 == s2);
        System.out.println(s1.equals(s2));

        System.out.println("StringBuffer");
        StringBuffer s3 = new StringBuffer("Karle");
        StringBuffer s4 = new StringBuffer("Karle");

        System.out.println(s3 == s4);
        System.out.println(s3.equals(s4));
    }
}
