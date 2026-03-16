package ObjectMethods;

class Student{
    String name;
    int age;
     Student(String name,int age){
        this.name = name;
        this.age = age;

    }

    @Override
    public String toString() {
        return name + " " + age;
    }
}
public class ToStringMethod {
    public static void main(String[] args) {

        Student student = new Student("ram",25);
        System.out.println(student);


    }
}
