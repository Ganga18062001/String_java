package Basicjava;

public class String_methods {
    public static void main(String[] args) {

        String name = "Ram";
//        String name = null;
//
//        int len = name.length();
//        System.out.println(len);

//        boolean check = name.isEmpty();
//        System.out.println(check);

//        String sen1 = " I am java developer ";
//        System.out.println(sen1);


//        String sen = " I am java developer ";
//        Boolean res = sen.trim().isEmpty();
//        System.out.println(res);


//        String name1 = "Ganga";
//        String name2 = "Ganga";
//        boolean result = name1.equals(name2);
//        System.out.println(result);

        String name1 = "Ganga";
        String name2 = "ganga";
//        boolean result = name1.equalsIgnoreCase(name2);
//        System.out.println(result);

//        System.out.println(name1.compareTo(name2));

//        System.out.println(name1.compareToIgnoreCase(name2));

//        String s1 = "Ganga";
//        String s2 = 10+10+s1 + 10 + "Prasad";
//        System.out.println(s2);

//        String s1 = "India";
//        String s2 = "policy";
//        System.out.println(String.join("+",s1,s2));

//        String s2 = "India is my country";
//        System.out.println(s2.subSequence(2,10));
//        System.out.println(s2.substring(5));

        String s1 = "India is my counttry";
//        System.out.println(s1.replace("is","was"));
//        String result = s1.toCharArray();
        System.out.println(s1.toCharArray());
//        System.out.println(s1[0]);
//        System.out.println(s1.toUpperCase());
//        System.out.println(s1.toLowerCase());

        int a = 10,b= 20;
        String s2 = String.valueOf(a);
        String s3 = String.valueOf(b);
        System.out.println(s2+s3);

    }
}
