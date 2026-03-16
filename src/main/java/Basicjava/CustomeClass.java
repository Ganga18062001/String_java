package Basicjava;

  final class Player{
     final private String name;
     final private int age;





     public Player(String name,int age){
         this.name = name;
         this.age = age;

     }
     public String getName(){
         return name;
     }

     public int getAge(){
         return age;
     }


//     public void print(){
//         System.out.println("Name is "+name+" and age is "+age);
//     }

}
public class CustomeClass {
    public static void main(String[] args) {

        Player player = new Player("ram",25);
        Player player1 = new Player("ramhh",255);
        System.out.println(player1.getName());
        System.out.println(player1.getAge());


//        player.print();
        System.out.println(player.getAge());
        System.out.println(player.getName());

        int age = 20;
        age = 21;


    }
}
