public class ObjectCount {
    public static void main(String[] args) {

                String s1 = new String("TDIT");
                String s2 = "TDIT";

                System.out.println(s1);
                System.out.println(s2);

                try {
                    Thread.sleep(1000000); // keep program alive for VisualVM
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }

