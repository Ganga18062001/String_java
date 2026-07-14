package Problems;

import java.util.HashMap;

public class CountCharacterInString {

    private static void characterCount(String inputString){
        HashMap<Character,Integer> charCount = new HashMap<>();

        char[] charArray = inputString.toCharArray();

        for(char c : charArray){
            if(charCount.containsKey(c)){

                charCount.put(c,charCount.get(c)+1);
            }else {
                charCount.put(c,1);
            }
        }
        System.out.println(inputString+" : "+charCount);

    }

    public static void main(String[] args) {
        characterCount("All Ias Well");
    }


}
