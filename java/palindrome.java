public class palindrome {
    public static void main (String args[]){
        String name="MALAYALAM";
        String name1="";
        for(int i=name.length()-1;i>=0;i--){
            name1=name1+name.charAt(i);
        }
         System.out.println(name);
        if(name.equals(name1)){
            System.out.println("palindrome");
        }
        else{
            System.out.println("not palindrome");
        }
    }
}
