package Problems;

class Reverse_string {
    String s1 = "MADAM";

    String resu = "";
    Reverse_string(){
        for(int i = s1.length()-1;i>=0;i--){
            resu = resu + s1.charAt(i);

        }
//        for (int i = 0; i < s1.length() ; i++) {
//            System.out.print(s1.charAt(i));
//
//        }
        System.out.println(resu);

    }


}
public class Reverse_str {
    public static void main(String[] args) {
        Reverse_string reverseString = new Reverse_string();

    }
}
