public class c21 {
     public static void main(String[] args) {

        //Find First Non-Repeated Character
        String str = "programming";

        for (int i = 0; i < str.length(); i++) {
            int count = 0;

            for (int j = 0; j < str.length(); j++) {
                if (str.charAt(i) == str.charAt(j)) {
                    count++;
                }
            }

            if (str.indexOf(str.charAt(i)) == i) {
                System.out.println(str.charAt(i) + " = " + count);
            }
        }
    }
}
