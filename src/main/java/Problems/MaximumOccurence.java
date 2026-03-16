package Problems;

public class MaximumOccurence {
    public static void main(String[] args) {
        String s = "Gangaprasad  kdl sml ksmk  skk ks msm ks";
        s = s.replaceAll("\\s","");

        int[] arr = new int[127];

        for (int i = 0; i < s.length(); i++) {
            arr[s.charAt(i)]++;
        }
        int max = 0;
        char c = ' ';
        for (int i = 0;i<arr.length;i++){
            if(arr[i]>max){
                max = arr[i];
                c = (char) i;
            }
        }
        System.out.println("Mximum occurance character is  "+c);




    }
}
