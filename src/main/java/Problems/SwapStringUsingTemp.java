package Problems;

public class SwapStringUsingTemp {
    public static void main(String[] args) {

        String a = "aaa";
        String b = "bbb";

        System.out.println("Before swapping");
        System.out.println("a : "+a);
        System.out.println("b : "+b);

        String temp = a ;
        a = b ;
        b = temp;

        System.out.println("After swapping");
        System.out.println("a : "+a);
        System.out.println("b : "+b);
    }
}
