package Basicjava;

public class stringBufferPrc {
    public static void main(String[] args) {



        StringBuffer s1 = new StringBuffer("Ram");
//        StringBuffer s2 = new StringBuffer("Ram");
        StringBuffer s3 = s1.append("Hello");
        System.out.println(s3);
        System.out.println(s1.capacity());


        s1.ensureCapacity(100);
        s1.setCharAt(1,'i');
        System.out.println(s1);
        System.out.println(s1.capacity());


//        System.out.println(s1.equals(s3));

    }

}
