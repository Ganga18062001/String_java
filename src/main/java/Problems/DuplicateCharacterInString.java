package Problems;

import java.util.HashMap;

class DuplicateCharactersInString{
    static void duplicateCar(String input){
        HashMap<Character,Integer> map = new HashMap<>();

        char[] charArray = input.toCharArray();

        for(char c : charArray){
            if(map.containsKey(c)){
                map.put(c,map.get(c)+1);
            }else {
                map.put(c,1);
            }
        }
        System.out.println(input+" : "+map);
    }

}
public class DuplicateCharacterInString {

    public static void main(String[] args) {
        DuplicateCharactersInString.duplicateCar("aaa 2bb ccc $");
    }

}
