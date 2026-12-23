public class c16 {
     public static void main(String args[]){
    
//remove space
        String name1="hello java programming";
        String str=name1.replace(" ","");
         System.out.print(str);
           System.out.println();
        //Replace space with -
        String str1=name1.replace(" ", "-");
        System.out.println(str1);
        System.out.println();

           String name="selva rubavathy";
        String result="";
        

        for(int i=0;i<name.length();i++){
            char ch=name.charAt(i);
            if(Character.isLetter(ch)){
               result=result+ch;
            }
            
            }
            System.out.print(result);
            
    }
}
