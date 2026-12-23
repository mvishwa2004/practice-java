class c10{
    public static void main(String args[]){
        //Print All Vowels in a String
        String name="selva rubavathy";
    
        for(int i=0;i<name.length();i++){
            char ch=name.charAt(i);
            if(("aeiouAEIOU".indexOf(ch)!=-1)){
                System.out.println(ch);
            }
        }
    }
}