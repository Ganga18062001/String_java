package Problems;

public class Reverse {
    public static void main(String[] args) {
        String str = " abcde fghi";
        char[] charArray = str.toCharArray();

        for (int i = charArray.length-1; i >= 0 ; i--) {

            System.out.print(charArray[i]);

        }
    }
}
