package immutableClass;

final class Emp1{
    final private int id;
    final private String name;

    Emp1(int id,String name){
        this.id = id;
        this.name = name;

    }
    public int getId(){
        return id;

    }

    public String getName(){
        return  name;
    }

    @Override
    public String toString() {
        return name;
    }
}

public class Employee {
    public static void main(String[] args) {

        Emp1 emp1 = new Emp1(1,"Ram");
        System.out.println(emp1.getId());
        System.out.println(emp1.getName());
        System.out.println(emp1);

        Emp1 em = new Emp1(2,"sita");
        System.out.println(em.getId());
        System.out.println(em.getName());

    }
}
