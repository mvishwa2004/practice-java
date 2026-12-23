public class c18 {
    public static void main(String args[]){
          String str = "HelloWorld";

          //Print even index characters

        for (int i = 0; i < str.length(); i += 2) {
            System.out.print(str.charAt(i) + " ");
        }
    }
}
