package Problems;

public class CharacterPercentage {

    static void characterPer(String input){

        int length = input.length();
        int upperCase = 0;
        int lowerCase = 0;
        int digit = 0;
        int other = 0;

        for (int i = 0; i < length - 1; i++) {

            char ch = input.charAt(i);

            if(Character.isUpperCase(ch)){
                upperCase++;
            } else if (Character.isLowerCase(ch)) {
                lowerCase++;
            } else if (Character.isDigit(ch)) {
                digit++;
            }else {
                other++;
            }


        }
        double perLowercase = (lowerCase*100.00)/length;
        double perUppercase = (upperCase*100.00)/length;
        double perDigit = (digit*100.00)/length;
        double perOther = (other*100.00)/length;

        System.out.println(String.format("%.2f%%",perLowercase));
        System.out.println(String.format("%.2f%%",perUppercase));
        System.out.println(String.format("%.2f%%",perDigit));
        System.out.println(String.format("%.2f%%",perOther));

    }

    public static void main(String[] args) {
        characterPer("Tiger Runs @ The Speed Of 100 km/hour.");
    }
}
