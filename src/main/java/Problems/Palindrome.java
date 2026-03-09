package Problems;

class Check_palindrome{
    String s2 = "madam";
    String s3 = "";
    Check_palindrome(){
        for (int j = s2.length()-1; j >= 0 ; j--) {

            s3 = s3 + s2.charAt(j);

        }
        if(s2.equals(s3)){
            System.out.println("Palindrome string is : "+s3);
        }else{
            System.out.println("This is not Palindrome string : "+s3);
        }
    }
}
public class Palindrome {
    public static void main(String[] args) {
        Check_palindrome checkPalindrome = new Check_palindrome();
    }
}
