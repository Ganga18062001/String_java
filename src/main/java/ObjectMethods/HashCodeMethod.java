package ObjectMethods;

class Test{
    void display(){
        System.out.println("display test mark");
    }
}
public class HashCodeMethod {
    public static void main(String[] args) {

        String s1 = "java ";
        System.out.println(s1);
        s1 = s1 + "programming";
        s1 = s1.concat("Golang");
        System.out.println(s1);

        Test test1 = new Test();
        Test test2 = new Test();
        System.out.println(test1);
        System.out.println(test2);

    }
}
