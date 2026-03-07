package Basicjava;

final class Student{
    final int mark = 10;
//    mark = 20;     we can not be modifiy

    final void display(int a){

    }//overlooading allowed
     void display(){

    }
}

//class Exam extends Student{//also we can not extend final clas
//    void display(){
//        System.out.println("We can not be modify final method");
//    } // method also , can  not be override method using final keyword
//}
public class string_final {
    public static void main(String[] args) {

        final StringBuffer s1 = new StringBuffer("Ganga");
        s1.append(" Prasad");
        System.out.println(s1);


        final String s2 = "Hello";
        s2.concat("world");
//        s2 = "world";
        System.out.println(s2);

    }
}
