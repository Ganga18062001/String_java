package string_prc;
class Student{
    private int RollNo;
    private String Name;

    public Student(int rollNo, String name) {
        RollNo = rollNo;
        Name = name;
    }

    public String toString(){
        return "My name is "+Name +" Roll No is "+RollNo;
    }

    public static void main(String[] args) {
        Student s = new Student(1,"Ganga");
        System.out.println(s.toString());
    }

}
