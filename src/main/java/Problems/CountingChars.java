package Problems;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CountingChars {
    static void characterCount(String inputString){
        HashMap<Character,Integer> countMap = new HashMap<>();
        char[] strArray = inputString.toCharArray();

        for(char c : strArray){
            if(countMap.containsKey(c)){
                countMap.put(c,countMap.get(c)+1);
            }else {
                countMap.put(c,1);
            }
        }
        System.out.println(inputString+" : "+countMap);
    }
    public static void main(String[] args) {

        characterCount("Java J2EE Java JSP J2EE");

        String str = "Java J2EE Java JSP J2EE";
        Map<Character, Long> map = str.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()));

        System.out.println(map);
    }
}
