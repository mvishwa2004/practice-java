import java.util.Arrays;

public class n2 {

    public static boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        char[] sArray = s.toCharArray();
        char[] tArray = t.toCharArray();

        Arrays.sort(sArray);
        Arrays.sort(tArray);

        return Arrays.equals(sArray, tArray);
    }

    public static void main(String[] args) {
        String s1 = "racecar";
        String s2 = "carrace";
        System.out.println(isAnagram(s1, s2)); // true

        String s3 = "jar";
        String s4 = "jam";
        System.out.println(isAnagram(s3, s4)); // false
    }
}


